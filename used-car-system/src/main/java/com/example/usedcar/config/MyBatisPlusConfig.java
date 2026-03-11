package com.example.usedcar.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MP核心配置：必须添加分页插件，否则分页不生效！
 */
@Configuration
public class MyBatisPlusConfig {

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 1. 添加MySQL分页插件（指定数据库类型，避免兼容问题）
        PaginationInnerInterceptor paginationInterceptor = new PaginationInnerInterceptor(DbType.MYSQL);
        // 2. 可选：设置分页溢出处理（超出总页数时返回最后一页，默认返回空）
        paginationInterceptor.setOverflow(true);
        // 3. 添加到拦截器链
        interceptor.addInnerInterceptor(paginationInterceptor);
        return interceptor;
    }
}