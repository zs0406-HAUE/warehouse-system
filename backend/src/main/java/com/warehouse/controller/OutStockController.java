package com.warehouse.controller;

import com.warehouse.common.Result;
import com.warehouse.entity.OutStock;
import com.warehouse.service.OutStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 出库记录 Controller
 */
@RestController
@RequestMapping("/api/outStock")
public class OutStockController {

    @Autowired
    private OutStockService outStockService;

    /** 出库记录列表 */
    @GetMapping("/list")
    public Result<List<OutStock>> list() {
        return Result.success(outStockService.list());
    }

    /** 新增出库（先检查库存，不足返回错误；管理员直接通过，普通用户进待审核） */
    @PostMapping
    public Result add(@RequestBody OutStock outStock) {
        return outStockService.add(outStock);
    }

    /** 审核通过出库单（仅管理员） */
    @PutMapping("/approve/{id}")
    public Result approve(@PathVariable Long id, @RequestBody OutStock body) {
        return outStockService.approve(id, body.getRole());
    }

    /** 驳回出库单（仅管理员） */
    @PutMapping("/reject/{id}")
    public Result reject(@PathVariable Long id, @RequestBody OutStock body) {
        return outStockService.reject(id, body.getRole());
    }

    /** 删除出库记录（软删除，标记 deleted=1，可在回收站恢复） */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id, @RequestBody(required = false) OutStock body) {
        String role = body == null ? null : body.getRole();
        return outStockService.delete(id, role);
    }

    /** 回收站：查询已删除的出库记录 */
    @GetMapping("/recyclebin")
    public Result<List<OutStock>> recyclebin() {
        return Result.success(outStockService.recyclebin());
    }

    /** 恢复出库记录（回收站还原） */
    @PutMapping("/restore/{id}")
    public Result restore(@PathVariable Long id) {
        return outStockService.restore(id);
    }
}
