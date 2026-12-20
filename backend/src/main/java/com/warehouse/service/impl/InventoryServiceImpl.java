package com.warehouse.service.impl;

import com.warehouse.entity.Inventory;
import com.warehouse.mapper.InventoryMapper;
import com.warehouse.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 库存 Service 实现
 */
@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public List<Inventory> list() {
        return inventoryMapper.selectAllWithProduct();
    }
}
