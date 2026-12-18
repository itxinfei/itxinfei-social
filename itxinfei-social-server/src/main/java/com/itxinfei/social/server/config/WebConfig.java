package com.itxinfei.social.server.config;

import com.itxinfei.social.server.interceptor.AdminTokenInterceptor;
import com.itxinfei.social.server.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private TokenInterceptor tokenInterceptor;

    @Autowired
    private AdminTokenInterceptor adminTokenInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //C端用户Token认证拦截器（排除管理后台路径与监控端点）
        registry.addInterceptor(this.tokenInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/admin/**", "/error", "/test-media/**", "/actuator/**");

        //管理后台Token拦截器（排除登录接口）
        registry.addInterceptor(this.adminTokenInterceptor)
                .addPathPatterns("/admin/**")
                .excludePathPatterns("/admin/login");
    }

    // 原 /test-media/** 本地文件静态映射已移除（2026-12-18）：
    // 指向的 d:/MyCode/mytanhua/test-assets/ 随项目改名早已不存在，接口长期 404；
    // 测试素材自 2026-10-30 起统一走 MinIO（minio.urlPrefix=http://192.168.20.133:9000/test-media/）。
}