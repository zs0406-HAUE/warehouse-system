package com.warehouse.service;

import com.warehouse.common.Result;
import com.warehouse.entity.OutStock;

import java.util.List;

/**
 * 出库记录 Service
 */
public interface OutStockService {

    /** 查询全部出库记录 */
    List<OutStock> list();

    /** 新增出库（先检查库存，不足返回错误；管理员直接通过并扣库存，普通用户进待审核） */
    Result add(OutStock outStock);

    /** 审核通过出库单（仅管理员，校验库存后扣减库存） */
    Result approve(Long id, String role);

    /** 驳回出库单（仅管理员，不扣库存也不加库存） */
    Result reject(Long id, String role);

    /** 删除出库记录（仅管理员；已审核单据删除时把数量加回库存） */
    Result delete(Long id, String role);

    /** 回收站：查询已删除的出库记录 */
    List<OutStock> recyclebin();

    /** 恢复出库记录（回收站还原，deleted=0） */
    Result restore(Long id);
}
