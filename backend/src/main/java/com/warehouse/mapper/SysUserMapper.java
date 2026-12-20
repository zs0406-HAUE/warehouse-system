package com.warehouse.mapper;

import com.warehouse.entity.SysUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 系统用户 Mapper
 */
public interface SysUserMapper {

    /** 根据用户名和密码查询用户（登录用） */
    SysUser selectByUsernameAndPwd(@Param("username") String username, @Param("password") String password);

    /** 查询全部用户 */
    List<SysUser> selectAll();

    /** 根据主键查询 */
    SysUser selectById(@Param("id") Long id);

    /** 新增用户 */
    int insert(SysUser user);

    /** 更新用户 */
    int update(SysUser user);

    /** 根据主键删除 */
    int deleteById(@Param("id") Long id);
}
