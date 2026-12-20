package com.warehouse.service.impl;

import com.warehouse.entity.Warehouse;
import com.warehouse.mapper.WarehouseMapper;
import com.warehouse.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 仓库 Service 实现
 */
@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseMapper warehouseMapper;

    @Override
    public List<Warehouse> list() {
        return warehouseMapper.selectAll();
    }

    @Override
    public Warehouse getById(Long id) {
        return warehouseMapper.selectById(id);
    }

    @Override
    public int add(Warehouse warehouse) {
        return warehouseMapper.insert(warehouse);
    }

    @Override
    public int update(Warehouse warehouse) {
        return warehouseMapper.update(warehouse);
    }

    @Override
    public int delete(Long id) {
        return warehouseMapper.deleteById(id);
    }
}
