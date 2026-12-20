package com.warehouse.controller;

import com.warehouse.common.Result;
import com.warehouse.entity.InStock;
import com.warehouse.service.InStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 入库记录 Controller
 */
@RestController
@RequestMapping("/api/inStock")
public class InStockController {

    @Autowired
    private InStockService inStockService;

    /** 入库记录列表 */
    @GetMapping("/list")
    public Result<List<InStock>> list() {
        return Result.success(inStockService.list());
    }

    /** 新增入库（自动加库存） */
    @PostMapping
    public Result add(@RequestBody InStock inStock) {
        return inStockService.add(inStock);
    }

    /** 删除入库记录（软删除，标记 deleted=1，可在回收站恢复） */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id, @RequestBody(required = false) InStock body) {
        String role = body == null ? null : body.getRole();
        return inStockService.delete(id, role);
    }

    /** 回收站：查询已删除的入库记录 */
    @GetMapping("/recyclebin")
    public Result<List<InStock>> recyclebin() {
        return Result.success(inStockService.recyclebin());
    }

    /** 恢复入库记录（回收站还原） */
    @PutMapping("/restore/{id}")
    public Result restore(@PathVariable Long id) {
        return inStockService.restore(id);
    }
}
