package com.warehouse.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商品 实体类
 */
public class Product {

    /** 主键 */
    private Long id;

    /** 商品编码 */
    private String code;

    /** 商品名称 */
    private String name;

    /** 商品分类 */
    private String category;

    /** 单位 */
    private String unit;

    /** 单价 */
    private BigDecimal price;

    /** 备注 */
    private String remark;

    /** 商品图片 */
    private String image;

    /** 所属仓库ID */
    private Long warehouseId;

    /** 所属仓库名称（联表查询，不映射到product表字段） */
    private String warehouseName;

    /** 库存数量（联表inventory查询，不映射到product表字段） */
    private Integer quantity;

    /** 创建时间 */
    private Date createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
