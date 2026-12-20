package com.warehouse.service.impl;

import com.warehouse.entity.SysUser;
import com.warehouse.mapper.SysUserMapper;
import com.warehouse.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统用户 Service 实现
 */
@Service
public class SysUserServiceImpl implements SysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public SysUser login(String username, String password) {
        return sysUserMapper.selectByUsernameAndPwd(username, password);
    }

    @Override
    public List<SysUser> list() {
        return sysUserMapper.selectAll();
    }

    @Override
    public int add(SysUser user) {
        return sysUserMapper.insert(user);
    }

    @Override
    public int update(SysUser user) {
        return sysUserMapper.update(user);
    }

    @Override
    public int delete(Long id) {
        return sysUserMapper.deleteById(id);
    }
}
