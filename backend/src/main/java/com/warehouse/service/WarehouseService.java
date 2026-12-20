package com.warehouse.service;

import com.warehouse.entity.Warehouse;

import java.util.List;

/**
 * 仓库 Service
 */
public interface WarehouseService {

    /** 查询全部仓库 */
    List<Warehouse> list();

    /** 根据ID查询 */
    Warehouse getById(Long id);

    /** 新增仓库 */
    int add(Warehouse warehouse);

    /** 更新仓库 */
    int update(Warehouse warehouse);

    /** 删除仓库 */
    int delete(Long id);
}
