package com.warehouse.service;

import com.warehouse.entity.Inventory;

import java.util.List;

/**
 * 库存 Service
 */
public interface InventoryService {

    /** 查询全部库存（联表查商品名） */
    List<Inventory> list();
}
