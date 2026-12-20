package com.warehouse.mapper;

import com.warehouse.entity.InStock;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 入库记录 Mapper
 */
public interface InStockMapper {

    /** 查询全部入库记录（联表查商品名） */
    List<InStock> selectAllWithProduct();

    /** 根据主键查询入库记录 */
    InStock selectById(@Param("id") Long id);

    /** 新增入库记录 */
    int insert(InStock inStock);

    /** 根据主键彻底删除入库记录 */
    int deleteById(@Param("id") Long id);

    /** 回收站：查询已删除的入库记录 */
    List<InStock> selectRecyclebin();

    /** 软删除入库记录（标记 deleted=1） */
    int softDeleteById(@Param("id") Long id);

    /** 恢复入库记录（deleted=0） */
    int restoreById(@Param("id") Long id);
}
