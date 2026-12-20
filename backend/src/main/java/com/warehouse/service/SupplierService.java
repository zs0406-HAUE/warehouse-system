package com.warehouse.service;

import com.warehouse.entity.Supplier;

import java.util.List;

/**
 * 供应商 Service
 */
public interface SupplierService {

    /** 查询全部供应商 */
    List<Supplier> list();

    /** 根据ID查询 */
    Supplier getById(Long id);

    /** 新增供应商 */
    int add(Supplier supplier);

    /** 更新供应商 */
    int update(Supplier supplier);

    /** 删除供应商 */
    int delete(Long id);
}
