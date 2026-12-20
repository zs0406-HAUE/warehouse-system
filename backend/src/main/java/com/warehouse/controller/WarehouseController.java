package com.warehouse.controller;

import com.warehouse.common.Result;
import com.warehouse.entity.Warehouse;
import com.warehouse.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 仓库 Controller
 */
@RestController
@RequestMapping("/api/warehouse")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    /** 仓库列表 */
    @GetMapping("/list")
    public Result<List<Warehouse>> list() {
        return Result.success(warehouseService.list());
    }

    /** 根据ID查询仓库 */
    @GetMapping("/{id}")
    public Result<Warehouse> getById(@PathVariable Long id) {
        return Result.success(warehouseService.getById(id));
    }

    /** 新增仓库 */
    @PostMapping
    public Result add(@RequestBody Warehouse warehouse) {
        warehouseService.add(warehouse);
        return Result.success();
    }

    /** 更新仓库 */
    @PutMapping
    public Result update(@RequestBody Warehouse warehouse) {
        warehouseService.update(warehouse);
        return Result.success();
    }

    /** 删除仓库 */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        warehouseService.delete(id);
        return Result.success();
    }
}
