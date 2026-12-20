package com.warehouse.mapper;

import com.warehouse.entity.Supplier;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品-供应商 关联 Mapper
 */
public interface ProductSupplierMapper {

    /** 根据商品ID查询关联的供应商列表 */
    List<Supplier> selectSuppliersByProductId(@Param("productId") Long productId);

    /** 根据商品ID删除全部关联 */
    int deleteByProductId(@Param("productId") Long productId);

    /** 新增商品-供应商关联 */
    int insertProductSupplier(@Param("productId") Long productId, @Param("supplierId") Long supplierId);
}
