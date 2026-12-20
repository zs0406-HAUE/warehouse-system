package com.warehouse.mapper;

import com.warehouse.entity.Supplier;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 供应商 Mapper
 */
public interface SupplierMapper {

    /** 查询全部供应商 */
    List<Supplier> selectAll();

    /** 根据主键查询 */
    Supplier selectById(@Param("id") Long id);

    /** 新增供应商 */
    int insert(Supplier supplier);

    /** 更新供应商 */
    int update(Supplier supplier);

    /** 根据主键删除 */
    int deleteById(@Param("id") Long id);
}
