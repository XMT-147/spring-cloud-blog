package com.bite.user;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/6/17 11:38
 */
@SpringBootTest
public class RedisTest {
    @Autowired
    private StringRedisTemplate redisTemplate;


    @Test
    void test(){
        redisTemplate.opsForValue().set("hello","spring");
        String val = redisTemplate.opsForValue().get("hello");
        System.out.println(val);

    }
}

