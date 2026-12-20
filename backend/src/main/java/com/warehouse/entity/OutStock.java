package com.warehouse.entity;

import java.util.Date;

/**
 * 出库记录 实体类
 */
public class OutStock {

    /** 主键 */
    private Long id;

    /** 订单编号 */
    private String orderNo;

    /** 商品ID */
    private Long productId;

    /** 出库数量 */
    private Integer quantity;

    /** 操作人 */
    private String operator;

    /** 备注 */
    private String remark;

    /** 创建时间 */
    private Date createTime;

    /** 联表查询：商品名称 */
    private String productName;

    /** 审核状态：pending=待审核，approved=已审核，rejected=已驳回 */
    private String status;

    /** 前端传入的当前登录用户角色（不映射数据库列，仅用于权限校验） */
    private String role;

    /** 软删除标记：0正常，1已删除（不映射前端表单） */
    private Integer deleted;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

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

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getDeleted() {
        return deleted;
    }

    public void setDeleted(Integer deleted) {
        this.deleted = deleted;
    }
}
