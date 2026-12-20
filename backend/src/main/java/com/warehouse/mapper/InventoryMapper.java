package com.warehouse.mapper;

import com.warehouse.entity.Inventory;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 库存 Mapper
 */
public interface InventoryMapper {

    /** 查询全部库存（联表查商品名） */
    List<Inventory> selectAllWithProduct();

    /** 根据商品ID查询库存 */
    Inventory selectByProductId(@Param("productId") Long productId);

    /** 增加库存 */
    int increaseQuantity(@Param("productId") Long productId, @Param("quantity") Integer quantity);

    /** 减少库存 */
    int decreaseQuantity(@Param("productId") Long productId, @Param("quantity") Integer quantity);

    /** 新增库存记录 */
    int insert(Inventory inventory);
}
