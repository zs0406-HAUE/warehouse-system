package com.warehouse.service.impl;

import com.warehouse.entity.Product;
import com.warehouse.entity.Supplier;
import com.warehouse.mapper.ProductMapper;
import com.warehouse.mapper.ProductSupplierMapper;
import com.warehouse.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 商品 Service 实现
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private ProductSupplierMapper productSupplierMapper;

    @Override
    public List<Product> list() {
        return productMapper.selectAll();
    }

    @Override
    public Product getById(Long id) {
        return productMapper.selectById(id);
    }

    @Override
    public int add(Product product) {
        // 未填写编码时，按分类前缀 + 分类内序号自动生成
        if (product.getCode() == null || product.getCode().trim().isEmpty()) {
            product.setCode(generateCode(product.getCategory()));
        }
        return productMapper.insert(product);
    }

    /**
     * 生成商品编码，格式：分类前缀-三位序号，例如 SM-007
     */
    private String generateCode(String category) {
        String prefix = codePrefix(category);
        int seq = productMapper.countByCategory(category) + 1;
        String code = String.format("%s-%03d", prefix, seq);
        // 若序号已被占用（如中间有删除），顺延到第一个可用序号
        while (productMapper.countByCode(code) > 0 && seq < 9999) {
            seq++;
            code = String.format("%s-%03d", prefix, seq);
        }
        return code;
    }

    /**
     * 分类对应的编码前缀
     */
    private String codePrefix(String category) {
        if (category == null) {
            return "QT";
        }
        switch (category) {
            case "数码电子": return "SM";
            case "数码配件": return "SP";
            case "存储设备": return "CC";
            case "办公用品": return "BG";
            case "办公家具": return "JJ";
            case "食品饮料": return "SY";
            case "日用百货": return "RB";
            case "服装鞋帽": return "FZ";
            case "图书文具": return "TS";
            case "清洁用品": return "QJ";
            default: return "QT";
        }
    }

    @Override
    public int update(Product product) {
        return productMapper.update(product);
    }

    @Override
    public int delete(Long id) {
        return productMapper.deleteById(id);
    }

    @Override
    public List<Supplier> getSuppliersByProductId(Long productId) {
        return productSupplierMapper.selectSuppliersByProductId(productId);
    }

    /**
     * 保存商品的供应商关联：先删除旧关联，再批量插入新关联
     * 加 @Transactional 保证删除与插入在同一事务中
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveSuppliers(Long productId, List<Long> supplierIds) {
        // 1. 先删除该商品原有的全部供应商关联
        productSupplierMapper.deleteByProductId(productId);

        // 2. 遍历新的供应商ID，逐个插入关联
        if (supplierIds != null) {
            for (Long supplierId : supplierIds) {
                productSupplierMapper.insertProductSupplier(productId, supplierId);
            }
        }
    }
}
