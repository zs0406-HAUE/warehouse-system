package com.warehouse.controller;

import com.warehouse.common.Result;
import com.warehouse.entity.Product;
import com.warehouse.entity.Supplier;
import com.warehouse.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 商品 Controller
 */
@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    /** 商品列表 */
    @GetMapping("/list")
    public Result<List<Product>> list() {
        return Result.success(productService.list());
    }

    /** 根据ID查询商品 */
    @GetMapping("/{id}")
    public Result<Product> getById(@PathVariable Long id) {
        return Result.success(productService.getById(id));
    }

    /** 新增商品 */
    @PostMapping
    public Result add(@RequestBody Product product) {
        productService.add(product);
        return Result.success();
    }

    /** 更新商品 */
    @PutMapping
    public Result update(@RequestBody Product product) {
        productService.update(product);
        return Result.success();
    }

    /** 删除商品 */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        productService.delete(id);
        return Result.success();
    }

    /** 查询商品关联的供应商列表 */
    @GetMapping("/{id}/suppliers")
    public Result<List<Supplier>> getSuppliers(@PathVariable Long id) {
        return Result.success(productService.getSuppliersByProductId(id));
    }

    /** 保存商品的供应商关联（body: {"supplierIds":[1,2,3]}） */
    @PutMapping("/{id}/suppliers")
    public Result saveSuppliers(@PathVariable Long id, @RequestBody Map<String, List<Long>> body) {
        List<Long> supplierIds = body.get("supplierIds");
        productService.saveSuppliers(id, supplierIds);
        return Result.success();
    }
}
