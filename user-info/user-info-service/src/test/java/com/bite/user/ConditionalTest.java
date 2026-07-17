package com.bite.user;

import org.junit.jupiter.api.Test;
import org.springframework.boot.system.JavaVersion;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.context.annotation.*;
import org.springframework.core.type.AnnotatedTypeMetadata;




/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/6/18 22:20
 */
@SpringBootTest

public class ConditionalTest {
    @Test
    void test() {
        System.out.println("执行test方法");
    }
}
    @Configuration
    class AppConfig{
        //如果Jdk17Confitional.matches返回true,则注册该Bean
        @Bean
        @Conditional(Jdk17Conditional.class)
        public JDK17 jdk17(){
            System.out.println("JDK17初始化了");

            return new JDK17();
        }
        //如果Jdk21Confitional.matches返回true,则注册该Bean

        @Bean
        @Conditional(Jdk21Conditional.class)
        public JDK21 jdk21(){
            System.out.println("JDK21初始化了");
            return new JDK21();
        }
        static class JDK17{};
        static class JDK21{};

        static class Jdk17Conditional implements Condition {
            @Override
            public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
                return JavaVersion.getJavaVersion().equals(JavaVersion.SEVENTEEN);
            }
        }

        static class Jdk21Conditional implements Condition {
            @Override
            public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
                return JavaVersion.getJavaVersion().equals(JavaVersion.TWENTY_ONE);
            }
        }

    }



