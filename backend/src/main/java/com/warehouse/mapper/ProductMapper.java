package com.warehouse.mapper;

import com.warehouse.entity.Product;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 商品 Mapper
 */
public interface ProductMapper {

    /** 查询全部商品 */
    List<Product> selectAll();

    /** 根据主键查询 */
    Product selectById(@Param("id") Long id);

    /** 新增商品 */
    int insert(Product product);

    /** 更新商品 */
    int update(Product product);

    /** 根据主键删除 */
    int deleteById(@Param("id") Long id);

    /** 统计某分类下的商品数量（用于生成分类内编码序号） */
    @Select("SELECT COUNT(*) FROM product WHERE category = #{category}")
    int countByCategory(@Param("category") String category);

    /** 检查编码是否已被占用 */
    @Select("SELECT COUNT(*) FROM product WHERE code = #{code}")
    int countByCode(@Param("code") String code);
}
