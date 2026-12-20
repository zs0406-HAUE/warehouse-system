package com.warehouse.mapper;

import com.warehouse.entity.OutStock;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 出库记录 Mapper
 */
public interface OutStockMapper {

    /** 查询全部出库记录（联表查商品名） */
    List<OutStock> selectAllWithProduct();

    /** 根据主键查询出库记录 */
    OutStock selectById(@Param("id") Long id);

    /** 新增出库记录 */
    int insert(OutStock outStock);

    /** 更新出库单审核状态 */
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    /** 根据主键彻底删除出库记录 */
    int deleteById(@Param("id") Long id);

    /** 回收站：查询已删除的出库记录 */
    List<OutStock> selectRecyclebin();

    /** 软删除出库记录（标记 deleted=1） */
    int softDeleteById(@Param("id") Long id);

    /** 恢复出库记录（deleted=0） */
    int restoreById(@Param("id") Long id);
}
