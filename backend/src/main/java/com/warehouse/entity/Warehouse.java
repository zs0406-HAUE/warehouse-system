package com.warehouse.entity;

import java.util.Date;

/**
 * 仓库 实体类
 */
public class Warehouse {

    /** 主键 */
    private Long id;

    /** 仓库名称 */
    private String name;

    /** 仓库类型 */
    private String type;

    /** 仓库地址 */
    private String address;

    /** 备注 */
    private String remark;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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
}
