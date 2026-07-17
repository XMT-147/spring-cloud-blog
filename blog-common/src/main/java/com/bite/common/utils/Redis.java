package com.bite.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.TimeUnit;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/6/18 11:53
 */
@Slf4j
public class Redis {


    private StringRedisTemplate redisTemplate;

    private static final String REDIS_SPLIT=":";
    private static final String REDIS_DEFAULT_PREFIX="default";

    public Redis(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }


    /**
     * redis get操作
     */
    public String get(String key) {
        try{
            return redisTemplate.opsForValue().get(key);
        }catch (Exception e){
            log.error("redis get error,key:{}",key);
            return null;
        }
    }
    /**
     * hasKey
     * true -存在 false -不存在
     */

    public boolean hasKey(String key) {

        try{
            return key==null?false:redisTemplate.hasKey(key);
        }catch (Exception e){
            log.error("redis hasKey error,key:{}",key);
            return false;
        }
    }

    /**
     * set key
     */
    public boolean set(String key,String value) {
        try {
            // 参数校验：key不能为null、不能是空字符串、不能全空格
            if (key == null || key.isBlank()) {
                log.error("redis set error，key不能为空");
                return false;
            }
            // value可以为空字符串，业务允许空值存储，只禁止null
            if (value == null) {
                log.error("redis set error，value不能为null");
                return false;
            }


            redisTemplate.opsForValue().set(key, value);
            return true;
        } catch (Exception e) {
            log.error("redis set error,key:{}, value:{},e:{}", key, value,e);
            return false;
        }
    }
        /**
         * set key,设置过期时间,单位为秒
         */
        public boolean set (String key, String value,long timeout){
            try {
                // 参数校验：key不能为null、不能是空字符串、不能全空格
                if (key == null || key.isBlank()) {
                    log.error("redis set error，key不能为空");
                    return false;
                }
                // value可以为空字符串，业务允许空值存储，只禁止null
                if (value == null) {
                    log.error("redis set error，value不能为null");
                    return false;
                }
                if (timeout > 0) {
                    redisTemplate.opsForValue().set(key, value, timeout, TimeUnit.SECONDS);
                } else {
                    set(key, value);
                }
                return true;
            } catch (Exception e) {
                log.error("redis set error,key:{}, value:{},e:{}", key, value,e);
                return false;
            }

        }

        //封装key,统一前缀
    public String buildKey(String prefix,String... args) {
            if(prefix==null){
                prefix=REDIS_DEFAULT_PREFIX;
            }
            StringBuilder key=new StringBuilder();
            key.append(prefix);
            if(args!=null){
                for(String arg:args){
                    key.append(REDIS_SPLIT).append(arg);
                }
            }
        return key.toString();
    }



}

