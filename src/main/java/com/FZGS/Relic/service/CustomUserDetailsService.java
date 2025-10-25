package com.FZGS.Relic.service;

import com.FZGS.Relic.bean.CustomUserDetails;
import com.FZGS.Relic.mapper.AdminMapper;
import com.FZGS.Relic.mapper.PermissionMapper;
import com.FZGS.Relic.mapper.RoleMapper;
import com.FZGS.Relic.pojo.Admin;
import com.FZGS.Relic.pojo.Permission;
import com.FZGS.Relic.pojo.Role;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Qualifier("customUserDetailsService")  // 明确指定要使用的 Bean
public class CustomUserDetailsService implements UserDetailsService {

@Autowired
private AdminMapper adminMapper;

// 需要添加RoleMapper和PermissionMapper
@Autowired
private RoleMapper roleMapper;

@Autowired
private PermissionMapper permissionMapper;
@Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    // 从数据库查询用户信息
    QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
    queryWrapper.eq("username", username);
    Admin admin = adminMapper.selectOne(queryWrapper);

    if (admin == null) {
        throw new UsernameNotFoundException("用户不存在");
    }

    // 查询用户角色和权限
  List<Role> roles = roleMapper.findRolesByAdminId(admin.getAid().intValue());
List<Permission> permissions = permissionMapper.findPermissionsByAdminId(admin.getAid().intValue());

    // 创建权限列表
    List<GrantedAuthority> authorities = new ArrayList<>();

    // 添加角色权限
    for (Role role : roles) {
        authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleName()));
    }

    // 添加具体权限
    for (Permission permission : permissions) {
        authorities.add(new SimpleGrantedAuthority(permission.getPermissionName()));
    }

    return new CustomUserDetails(
            admin.getAid(),
            admin.getUsername(),
            admin.getPassword(),
            authorities
    );
}

}
