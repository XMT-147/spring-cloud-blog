package com.bite.common.config;

import com.bite.common.utils.Redis;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/6/18 12:23
 */
@Configuration
public class RedisConfig {
    @Bean
    //Conditional扩展,需要该服务对应的配置里符合这个条件才可以使用这个注入的Bean
    @ConditionalOnProperty(prefix = "spring.data.redis",name = "host")
    //只有配置文件中存在spring.data.redis.host配置项时，
    // 才会把 Redis 工具类注册为 Bean 放入 Spring 容器；
    // 没配置该属性就不创建这个 Bean，防止未配置 Redis 时报错
    //如blog服务配置没有redis相关配置,所以该服务就不创建这个bean,而user服务则有这个redis配置,则创建这个Bean

    public Redis redis(StringRedisTemplate stringRedisTemplate) {
        return new Redis(stringRedisTemplate);
    }
}

