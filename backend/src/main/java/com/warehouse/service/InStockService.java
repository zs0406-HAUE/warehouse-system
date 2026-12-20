package com.warehouse.service;

import com.warehouse.common.Result;
import com.warehouse.entity.InStock;

import java.util.List;

/**
 * 入库记录 Service
 */
public interface InStockService {

    /** 查询全部入库记录 */
    List<InStock> list();

    /** 新增入库（自动加库存） */
    Result add(InStock inStock);

    /** 删除入库记录（软删除，标记 deleted=1，可在回收站恢复） */
    Result delete(Long id, String role);

    /** 回收站：查询已删除的入库记录 */
    List<InStock> recyclebin();

    /** 恢复入库记录（回收站还原，deleted=0） */
    Result restore(Long id);
}
