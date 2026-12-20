package com.warehouse.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 统计报表 Mapper（注解 SQL，无需 XML）
 */
public interface StatisticsMapper {

    /** 商品种类数 */
    @Select("SELECT COUNT(*) FROM product")
    Long countProducts();

    /** 库存总量 */
    @Select("SELECT IFNULL(SUM(quantity),0) FROM inventory")
    Long sumQuantity();

    /** 库存总价值 */
    @Select("SELECT IFNULL(SUM(i.quantity * p.price),0) FROM inventory i JOIN product p ON i.product_id = p.id")
    Double sumValue();

    /** 今日入库总量 */
    @Select("SELECT IFNULL(SUM(quantity),0) FROM in_stock WHERE deleted = 0 AND DATE(create_time) = CURDATE()")
    Long todayIn();

    /** 今日出库总量（已审核） */
    @Select("SELECT IFNULL(SUM(quantity),0) FROM out_stock WHERE deleted = 0 AND status = 'approved' AND DATE(create_time) = CURDATE()")
    Long todayOut();

    /** 待审核出库单数 */
    @Select("SELECT COUNT(*) FROM out_stock WHERE deleted = 0 AND status = 'pending'")
    Long pendingOutCount();

    /** 库存预警数量（低于阈值） */
    @Select("SELECT COUNT(*) FROM inventory WHERE quantity < #{threshold}")
    Long lowStockCount(@Param("threshold") Integer threshold);

    /** 按仓库统计库存数量与价值（柱状图） */
    @Select("SELECT w.name AS name, " +
            "IFNULL(SUM(i.quantity),0) AS quantity, " +
            "IFNULL(SUM(i.quantity * p.price),0) AS value " +
            "FROM warehouse w " +
            "LEFT JOIN product p ON p.warehouse_id = w.id " +
            "LEFT JOIN inventory i ON i.product_id = p.id " +
            "GROUP BY w.id, w.name ORDER BY w.id")
    List<Map<String, Object>> stockByWarehouse();

    /** 按商品分类统计库存数量与价值（饼图） */
    @Select("SELECT IFNULL(p.category,'未分类') AS name, " +
            "IFNULL(SUM(i.quantity),0) AS quantity, " +
            "IFNULL(SUM(i.quantity * p.price),0) AS value " +
            "FROM product p LEFT JOIN inventory i ON i.product_id = p.id " +
            "GROUP BY p.category ORDER BY value DESC")
    List<Map<String, Object>> stockByCategory();

    /** 近 N 天入库趋势 */
    @Select("SELECT DATE_FORMAT(DATE(create_time), '%m-%d') AS day, IFNULL(SUM(quantity),0) AS qty " +
            "FROM in_stock WHERE deleted = 0 AND create_time >= DATE_SUB(CURDATE(), INTERVAL #{days} - 1 DAY) " +
            "GROUP BY day ORDER BY MIN(create_time)")
    List<Map<String, Object>> inTrend(@Param("days") Integer days);

    /** 近 N 天出库趋势（已审核） */
    @Select("SELECT DATE_FORMAT(DATE(create_time), '%m-%d') AS day, IFNULL(SUM(quantity),0) AS qty " +
            "FROM out_stock WHERE deleted = 0 AND status = 'approved' AND create_time >= DATE_SUB(CURDATE(), INTERVAL #{days} - 1 DAY) " +
            "GROUP BY day ORDER BY MIN(create_time)")
    List<Map<String, Object>> outTrend(@Param("days") Integer days);

    /** 库存明细分页查询（联表商品、仓库，支持关键字过滤） */
    @Select("<script>" +
            "SELECT i.product_id AS productId, p.name AS productName, IFNULL(p.category,'未分类') AS category, " +
            "w.name AS warehouseName, p.unit AS unit, i.quantity AS quantity, p.price AS price, " +
            "(i.quantity * p.price) AS totalValue, i.update_time AS updateTime " +
            "FROM inventory i " +
            "JOIN product p ON p.id = i.product_id " +
            "LEFT JOIN warehouse w ON w.id = p.warehouse_id " +
            "<where>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (p.name LIKE CONCAT('%', #{keyword}, '%') OR p.category LIKE CONCAT('%', #{keyword}, '%'))" +
            "</if>" +
            "</where>" +
            "ORDER BY i.product_id LIMIT #{offset}, #{pageSize}" +
            "</script>")
    List<Map<String, Object>> inventoryPage(@Param("keyword") String keyword,
                                            @Param("offset") Integer offset,
                                            @Param("pageSize") Integer pageSize);

    /** 库存明细总数（与分页查询同条件） */
    @Select("<script>" +
            "SELECT COUNT(*) FROM inventory i JOIN product p ON p.id = i.product_id " +
            "<where>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (p.name LIKE CONCAT('%', #{keyword}, '%') OR p.category LIKE CONCAT('%', #{keyword}, '%'))" +
            "</if>" +
            "</where>" +
            "</script>")
    Long inventoryCount(@Param("keyword") String keyword);

    /** 库存预警列表（低于阈值） */
    @Select("SELECT i.product_id AS productId, p.name AS productName, p.unit AS unit, " +
            "i.quantity AS quantity, p.price AS price, w.name AS warehouseName, " +
            "i.update_time AS updateTime " +
            "FROM inventory i " +
            "JOIN product p ON p.id = i.product_id " +
            "LEFT JOIN warehouse w ON w.id = p.warehouse_id " +
            "WHERE i.quantity < #{threshold} ORDER BY i.quantity ASC")
    List<Map<String, Object>> lowStockList(@Param("threshold") Integer threshold);
}
