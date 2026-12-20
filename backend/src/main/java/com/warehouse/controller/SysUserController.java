package com.warehouse.controller;

import com.warehouse.common.Result;
import com.warehouse.entity.SysUser;
import com.warehouse.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 系统用户 Controller
 */
@RestController
@RequestMapping("/api")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    /**
     * 登录
     * 入参：{username, password}
     */
    @PostMapping("/login")
    public Result<SysUser> login(@RequestBody SysUser user) {
        SysUser loginUser = sysUserService.login(user.getUsername(), user.getPassword());
        if (loginUser == null) {
            return Result.error("用户名或密码错误");
        }
        // 不返回密码
        loginUser.setPassword(null);
        return Result.success(loginUser);
    }

    /** 用户列表 */
    @GetMapping("/user/list")
    public Result<List<SysUser>> list() {
        List<SysUser> list = sysUserService.list();
        // 列表里也不返回密码
        list.forEach(u -> u.setPassword(null));
        return Result.success(list);
    }

    /** 新增用户 */
    @PostMapping("/user")
    public Result add(@RequestBody SysUser user) {
        sysUserService.add(user);
        return Result.success();
    }

    /** 更新用户 */
    @PutMapping("/user")
    public Result update(@RequestBody SysUser user) {
        sysUserService.update(user);
        return Result.success();
    }

    /** 删除用户 */
    @DeleteMapping("/user/{id}")
    public Result delete(@PathVariable Long id) {
        sysUserService.delete(id);
        return Result.success();
    }
}
