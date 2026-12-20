package com.warehouse.controller;

import com.warehouse.common.Result;
import com.warehouse.entity.Supplier;
import com.warehouse.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 供应商 Controller
 */
@RestController
@RequestMapping("/api/supplier")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    /** 供应商列表 */
    @GetMapping("/list")
    public Result<List<Supplier>> list() {
        return Result.success(supplierService.list());
    }

    /** 根据ID查询供应商 */
    @GetMapping("/{id}")
    public Result<Supplier> getById(@PathVariable Long id) {
        return Result.success(supplierService.getById(id));
    }

    /** 新增供应商 */
    @PostMapping
    public Result add(@RequestBody Supplier supplier) {
        supplierService.add(supplier);
        return Result.success();
    }

    /** 更新供应商 */
    @PutMapping
    public Result update(@RequestBody Supplier supplier) {
        supplierService.update(supplier);
        return Result.success();
    }

    /** 删除供应商 */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        supplierService.delete(id);
        return Result.success();
    }
}
