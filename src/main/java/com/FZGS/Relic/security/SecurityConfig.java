package com.FZGS.Relic.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
/**
 * Spring Security配置类
 */
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {
/**
 * Spring Security配置类
 */
   @Override
protected void configure(HttpSecurity http) throws Exception {
    // 自定义表单登录
    http.formLogin()
            .loginPage("/backstage/admin_login")
            .usernameParameter("username")
            .passwordParameter("password")
            .loginProcessingUrl("/backstage/admin/login")
            .successForwardUrl("/backstage/index")
            .failureForwardUrl("/backstage/admin_fail")
            .and()
            .authorizeRequests()
            .antMatchers("/backstage/backup/**").authenticated();
    // 权限拦截配置
    http.authorizeRequests()
            // 确保这些配置正确
            .antMatchers("/backstage/admin/**").hasAnyAuthority("/admin/all")
            .antMatchers("/backstage/admin/login").permitAll()
            .antMatchers("/backstage/admin_fail").permitAll()
            .antMatchers("/backstage/admin_login").permitAll()
            .antMatchers("/ai/**").permitAll()
            .antMatchers("/backstage/js/**").permitAll()
            .antMatchers("/**/*.css", "/**/*.js").permitAll()
            // 放行公共资源
            .antMatchers("/backstage/index").authenticated()
            // 系统管理相关路径权限控制
            .antMatchers("/backstage/admin/**").hasAnyAuthority("/admin/all")
            .antMatchers("/backstage/role/**").hasAnyAuthority("/role/all")
            .antMatchers("/backstage/permission/**").hasAnyAuthority("/permission/all")
            // 文物管理相关路径权限控制
            .antMatchers("/backstage/type/**").hasAnyAuthority("/type/all")
            .antMatchers("/backstage/relics/**").hasAnyAuthority("/relics/all")
            // 地区管理相关路径权限控制
            .antMatchers("/backstage/region/**").hasAnyAuthority("/region/all")
            // 功能管理相关路径权限控制
            .antMatchers("/backstage/repair/**").hasAnyAuthority("/repair/list")
            .antMatchers("/backstage/analysis/**").hasAnyAuthority("/analysis/data")
            // 展览管理相关路径权限控制
            .antMatchers("/backstage/exhibition/all").hasAnyAuthority("/exhibition/all")
            .antMatchers("/backstage/exhibition/list").hasAnyAuthority("/exhibition/list")
            .antMatchers("/backstage/exhibition/favorites").authenticated()
            .antMatchers("/backstage/exhibition/favorite/**").authenticated()
            .antMatchers("/backstage/exhibition/unfavorite/**").authenticated()
            .antMatchers("/backstage/exhibition/checkfavorite/**").authenticated()
            // 系统运维相关路径权限控制
            .antMatchers("/backstage/log/**").hasAnyAuthority("/log/list")
            .antMatchers("/backstage/backup/**").hasAnyAuthority("/backup/list")
            // 其余后台路径需要认证
            .antMatchers("/backstage/**").authenticated();

    // 退出登录配置
    http.logout()
            .logoutUrl("/backstage/admin/logout")
            .logoutSuccessUrl("/backstage/admin_login")
            .clearAuthentication(true)
            .invalidateHttpSession(true);

    // 异常处理
    http.exceptionHandling()
            .accessDeniedHandler(new MyAccessDeniedHandler());

    // 关闭csrf防护
    http.csrf().disable();
    // 开启跨域访问
    http.cors();
}


    // 密码加密器
    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
//        return null;
    }

//    @Qualifier("customUserDetailsService")
    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
    }
}
