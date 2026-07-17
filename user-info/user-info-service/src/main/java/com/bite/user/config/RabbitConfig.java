package com.bite.user.config;

import com.bite.common.constant.Constants;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/7/15 23:29
 */
@Configuration
public class RabbitConfig {
//    @Bean("userQueue")
//    public Queue userQueue(){
//        return QueueBuilder.durable(Constants.USER_QUEUE_NAME).build();
//    }
//    @Bean("userExchange")
//    public FanoutExchange fanoutExchange(){
//        return ExchangeBuilder.fanoutExchange(Constants.USER_EXCHANE_NAME).durable(true).build();
//    }
//    @Bean("userBinding")
//    public Binding userBinding(@Qualifier("userQueue") Queue userQueue, @Qualifier("userExchange") FanoutExchange userExchange){
//        return  BindingBuilder.bind(userQueue).to(userExchange);
//    }
}

