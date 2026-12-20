package com.warehouse.mapper;

import com.warehouse.entity.Warehouse;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 仓库 Mapper
 */
public interface WarehouseMapper {

    /** 查询全部仓库 */
    List<Warehouse> selectAll();

    /** 根据主键查询 */
    Warehouse selectById(@Param("id") Long id);

    /** 新增仓库 */
    int insert(Warehouse warehouse);

    /** 更新仓库 */
    int update(Warehouse warehouse);

    /** 根据主键删除 */
    int deleteById(@Param("id") Long id);
}
