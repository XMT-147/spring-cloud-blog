package com.bite.user;

import com.bite.common.utils.Redis;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/6/18 12:25
 */
@SpringBootTest
public class RedisClientTest {
    @Autowired
    private Redis redis;

    @Test
    void test(){
        redis.set("aa","bb");
    }
}

