package com.example.gateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

/**
 * Spring Cloud Gateway 路由配置类
 * 配置服务路由规则、过滤器和限流策略
 */
@Configuration
public class RouteConfig {

    /**
     * 自定义路由定位器
     * 配置各个微服务的路由规则
     *
     * @param builder 路由定位器构建器
     * @return 配置好的路由定位器
     */
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Demo 服务路由配置
                .route("demo-service", r -> r
                        // 匹配以 /demo 开头的请求路径
                        .path("/demo/**")
                        // 配置过滤器
                        .filters(f -> f
                                // 去掉路径的第一个前缀（例如 /demo/api → /api）
                                .stripPrefix(1)
                                // 配置请求限流
                                .requestRateLimiter(c -> c
                                        // 设置 Redis 限流器
                                        .setRateLimiter(redisRateLimiter())
                                        // 设置 Key 解析器（用于识别限流对象）
                                        .setKeyResolver(keyResolver())
                                )
                        )
                        // 转发到 Demo 服务地址
                        .uri("http://localhost:8083")
                )
                // OSS 服务路由配置
                .route("oss-service", r -> r
                        // 匹配以 /oss 开头的请求路径
                        .path("/oss/**")
                        // 配置过滤器
                        .filters(f -> f
                                // 去掉路径的第一个前缀
                                .stripPrefix(1)
                        )
                        // 转发到 OSS 服务地址
                        .uri("http://localhost:8082")
                )
                .build();
    }

    /**
     * Redis 限流器配置
     * 使用令牌桶算法实现限流
     *
     * @return RedisRateLimiter 实例
     */
    @Bean
    public RedisRateLimiter redisRateLimiter() {
        // 参数1：replenishRate - 每秒允许通过的请求数（令牌桶填充速率）
        // 参数2：burstCapacity - 令牌桶最大容量（允许的突发请求数）
        return new RedisRateLimiter(1, 1);
    }

    /**
     * Key 解析器
     * 用于从请求中提取限流的 Key（这里使用客户端 IP 地址）
     *
     * @return KeyResolver 实例
     */
    @Bean
    public KeyResolver keyResolver() {
        return exchange -> Mono.justOrEmpty(
                // 获取请求的远程地址
                exchange.getRequest().getRemoteAddress()
        ).map(address -> address.getAddress().getHostAddress());
    }
}
