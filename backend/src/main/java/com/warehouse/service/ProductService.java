package com.warehouse.service;

import com.warehouse.entity.Product;
import com.warehouse.entity.Supplier;

import java.util.List;

/**
 * 商品 Service
 */
public interface ProductService {

    /** 查询全部商品 */
    List<Product> list();

    /** 根据ID查询 */
    Product getById(Long id);

    /** 新增商品 */
    int add(Product product);

    /** 更新商品 */
    int update(Product product);

    /** 删除商品 */
    int delete(Long id);

    /** 查询商品关联的供应商列表 */
    List<Supplier> getSuppliersByProductId(Long productId);

    /** 保存商品的供应商关联（先清空再批量插入） */
    void saveSuppliers(Long productId, List<Long> supplierIds);
}
