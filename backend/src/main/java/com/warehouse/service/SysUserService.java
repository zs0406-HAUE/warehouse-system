package com.warehouse.service;

import com.warehouse.entity.SysUser;

import java.util.List;

/**
 * 系统用户 Service
 */
public interface SysUserService {

    /** 登录 */
    SysUser login(String username, String password);

    /** 查询全部用户 */
    List<SysUser> list();

    /** 新增用户 */
    int add(SysUser user);

    /** 更新用户 */
    int update(SysUser user);

    /** 删除用户 */
    int delete(Long id);
}
