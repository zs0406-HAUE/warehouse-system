package com.warehouse.service.impl;

import com.warehouse.common.Result;
import com.warehouse.entity.Inventory;
import com.warehouse.entity.OutStock;
import com.warehouse.mapper.InventoryMapper;
import com.warehouse.mapper.OutStockMapper;
import com.warehouse.service.OutStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 出库记录 Service 实现
 */
@Service
public class OutStockServiceImpl implements OutStockService {

    @Autowired
    private OutStockMapper outStockMapper;

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public List<OutStock> list() {
        return outStockMapper.selectAllWithProduct();
    }

    /**
     * 新增出库记录：
     * 1. 校验数量 > 0
     * 2. 查库存，不足返回错误（无论角色，防止待审核单日后审核通过时库存不够）
     * 3. 管理员：status=approved，直接扣减库存
     *    普通用户：status=pending，不扣库存，等待管理员审核
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result add(OutStock outStock) {
        // 1. 校验出库数量
        if (outStock.getQuantity() == null || outStock.getQuantity() <= 0) {
            return Result.error("出库数量必须大于0");
        }

        // 2. 查询库存并判断是否充足
        Inventory inventory = inventoryMapper.selectByProductId(outStock.getProductId());
        if (inventory == null || inventory.getQuantity() == null
                || inventory.getQuantity() < outStock.getQuantity()) {
            return Result.error(500, "库存不足");
        }

        // 3. 生成出库订单编号：OUT + 时间戳 + 三位随机数
        String orderNo = "OUT" + new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date())
                + String.format("%03d", new java.util.Random().nextInt(1000));
        outStock.setOrderNo(orderNo);

        // 4. 根据角色决定审核状态与是否扣库存
        if ("admin".equals(outStock.getRole())) {
            // 管理员直接通过，扣减库存
            outStock.setStatus("approved");
            inventoryMapper.decreaseQuantity(outStock.getProductId(), outStock.getQuantity());
        } else {
            // 普通用户提交，进待审核，暂不扣库存
            outStock.setStatus("pending");
        }

        // 5. 新增出库记录
        outStockMapper.insert(outStock);

        return Result.success();
    }

    /**
     * 审核通过：仅管理员；单据必须是待审核状态；再次校验库存，
     * 通过后扣减库存并把状态改为 approved
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result approve(Long id, String role) {
        // 1. 权限校验
        if (!"admin".equals(role)) {
            return Result.error(403, "权限不足，仅管理员可审核");
        }

        // 2. 查询出库记录
        OutStock outStock = outStockMapper.selectById(id);
        if (outStock == null) {
            return Result.error(500, "出库记录不存在");
        }

        // 3. 状态校验
        if (!"pending".equals(outStock.getStatus())) {
            return Result.error(500, "该单据不是待审核状态");
        }

        // 4. 再次校验库存
        Inventory inventory = inventoryMapper.selectByProductId(outStock.getProductId());
        if (inventory == null || inventory.getQuantity() == null
                || inventory.getQuantity() < outStock.getQuantity()) {
            return Result.error(500, "库存不足，无法通过审核");
        }

        // 5. 扣减库存并更新状态
        inventoryMapper.decreaseQuantity(outStock.getProductId(), outStock.getQuantity());
        outStockMapper.updateStatus(id, "approved");

        return Result.success();
    }

    /**
     * 驳回：仅管理员；单据必须是待审核状态；只改状态为 rejected，
     * 不扣库存也不加库存
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result reject(Long id, String role) {
        // 1. 权限校验
        if (!"admin".equals(role)) {
            return Result.error(403, "权限不足，仅管理员可审核");
        }

        // 2. 查询出库记录
        OutStock outStock = outStockMapper.selectById(id);
        if (outStock == null) {
            return Result.error(500, "出库记录不存在");
        }

        // 3. 状态校验
        if (!"pending".equals(outStock.getStatus())) {
            return Result.error(500, "该单据不是待审核状态");
        }

        // 4. 更新状态为已驳回（不做任何库存变动）
        outStockMapper.updateStatus(id, "rejected");

        return Result.success();
    }

    /**
     * 删除出库记录（仅管理员）：
     * 已审核（approved）单据出库时扣过库存，删除时把数量加回库存；
     * 待审核（pending）、已驳回（rejected）单据未扣库存，直接删除记录。
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result delete(Long id, String role) {
        // 1. 权限校验
        if (!"admin".equals(role)) {
            return Result.error(403, "权限不足，仅管理员可删除");
        }

        // 2. 查询出库记录
        OutStock outStock = outStockMapper.selectById(id);
        if (outStock == null) {
            return Result.error(500, "出库记录不存在");
        }

        // 3. 已审核单据删除时把数量加回库存
        if ("approved".equals(outStock.getStatus())) {
            Inventory inventory = inventoryMapper.selectByProductId(outStock.getProductId());
            if (inventory == null) {
                Inventory newInv = new Inventory();
                newInv.setProductId(outStock.getProductId());
                newInv.setQuantity(outStock.getQuantity());
                inventoryMapper.insert(newInv);
            } else {
                inventoryMapper.increaseQuantity(outStock.getProductId(), outStock.getQuantity());
            }
        }

        // 4. 软删除（标记 deleted=1，从正常列表隐藏，可在回收站恢复）
        outStockMapper.softDeleteById(id);

        return Result.success();
    }

    /** 回收站：查询已删除的出库记录 */
    @Override
    public List<OutStock> recyclebin() {
        return outStockMapper.selectRecyclebin();
    }

    /** 恢复出库记录（回收站还原，deleted=0） */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result restore(Long id) {
        OutStock outStock = outStockMapper.selectById(id);
        if (outStock == null) {
            return Result.error(500, "出库记录不存在");
        }
        outStockMapper.restoreById(id);
        return Result.success();
    }
}
