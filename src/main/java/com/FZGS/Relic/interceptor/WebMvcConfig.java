package com.FZGS.Relic.interceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
/**
 * 配置外部图片存储目录的访问映射
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置外部图片存储目录的访问映射
        // "file:D:/文物修复图片存储/" 是图片在服务器磁盘的存储路径
        // "/repair-images/**" 是前端访问图片的 URL 前缀
        registry.addResourceHandler("/repair-images/**")
                .addResourceLocations("file:D:/文物修复图片存储/");
    }
}