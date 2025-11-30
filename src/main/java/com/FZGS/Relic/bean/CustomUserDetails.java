package com.FZGS.Relic.bean;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
/**
 * 自定义用户详情类
 */
public class CustomUserDetails implements UserDetails {
    private Long id;
    private String username;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;

    // 构造函数
    public CustomUserDetails(Long id, String username, String password,
                             Collection<? extends GrantedAuthority> authorities) {
        this.id = id;  // 直接赋值，无需转换
        this.username = username;
        this.password = password;
        this.authorities = authorities;
    }

    public Long getId() {
        return id;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;  // 修改为 true
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;  // 修改为 true
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;  // 修改为 true
    }

    @Override
    public boolean isEnabled() {
        return true;  // 修改为 true
    }
}
