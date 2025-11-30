// WebConfig.java
package com.FZGS.Relic.interceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
/**
 * 配置静态资源映射
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Value("${backup.path}")
    private String backupPath;
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射备份目录到Web路径
        registry.addResourceHandler("/backup/**")
                .addResourceLocations("file:" + backupPath + "/");
    }
}
