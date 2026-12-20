package com.warehouse.entity;

import java.util.Date;

/**
 * 库存 实体类
 */
public class Inventory {

    /** 商品ID */
    private Long productId;

    /** 库存数量 */
    private Integer quantity;

    /** 更新时间 */
    private Date updateTime;

    /** 联表查询：商品名称 */
    private String productName;

    /** 联表查询：商品单位 */
    private String unit;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
