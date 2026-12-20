package com.warehouse.service.impl;

import com.warehouse.common.Result;
import com.warehouse.entity.InStock;
import com.warehouse.entity.Inventory;
import com.warehouse.mapper.InStockMapper;
import com.warehouse.mapper.InventoryMapper;
import com.warehouse.service.InStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 入库记录 Service 实现
 */
@Service
public class InStockServiceImpl implements InStockService {

    @Autowired
    private InStockMapper inStockMapper;

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public List<InStock> list() {
        return inStockMapper.selectAllWithProduct();
    }

    /**
     * 新增入库记录，并自动增加库存
     * 加 @Transactional 保证入库记录与库存更新在同一事务中
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result add(InStock inStock) {
        // 0. 权限校验：只有管理员才能操作入库
        if (!"admin".equals(inStock.getRole())) {
            return Result.error(403, "权限不足，只有管理员才能操作入库");
        }

        // 1. 生成入库订单编号：IN + 时间戳 + 三位随机数
        String orderNo = "IN" + new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date())
                + String.format("%03d", new java.util.Random().nextInt(1000));
        inStock.setOrderNo(orderNo);

        // 2. 新增入库记录
        inStockMapper.insert(inStock);

        // 3. 检查该商品是否已有库存记录
        Inventory inventory = inventoryMapper.selectByProductId(inStock.getProductId());
        if (inventory == null) {
            // 没有则新建一条库存记录
            Inventory newInv = new Inventory();
            newInv.setProductId(inStock.getProductId());
            newInv.setQuantity(inStock.getQuantity());
            inventoryMapper.insert(newInv);
        } else {
            // 已有则增加库存
            inventoryMapper.increaseQuantity(inStock.getProductId(), inStock.getQuantity());
        }

        return Result.success();
    }

    /**
     * 删除入库记录（仅管理员）：
     * 入库时给库存加过数量，删除时把这部分数量从库存中减回，再删除记录。
     * 若当前库存小于该入库数量，为避免库存变负数，拒绝删除。
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result delete(Long id, String role) {
        // 1. 权限校验
        if (!"admin".equals(role)) {
            return Result.error(403, "权限不足，仅管理员可删除");
        }

        // 2. 查询入库记录
        InStock record = inStockMapper.selectById(id);
        if (record == null) {
            return Result.error(500, "入库记录不存在");
        }

        // 3. 检查库存是否足够减回
        Inventory inventory = inventoryMapper.selectByProductId(record.getProductId());
        if (inventory == null || inventory.getQuantity() == null
                || inventory.getQuantity() < record.getQuantity()) {
            return Result.error(500, "当前库存不足，无法删除该入库记录");
        }

        // 4. 把入库数量从库存中减回，再软删除记录（标记 deleted=1，可在回收站恢复）
        inventoryMapper.decreaseQuantity(record.getProductId(), record.getQuantity());
        inStockMapper.softDeleteById(id);

        return Result.success();
    }

    /** 回收站：查询已删除的入库记录 */
    @Override
    public List<InStock> recyclebin() {
        return inStockMapper.selectRecyclebin();
    }

    /** 恢复入库记录（回收站还原，deleted=0） */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result restore(Long id) {
        InStock record = inStockMapper.selectById(id);
        if (record == null) {
            return Result.error(500, "入库记录不存在");
        }
        inStockMapper.restoreById(id);
        return Result.success();
    }
}
