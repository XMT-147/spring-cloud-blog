package com.bite.user;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/7/17 13:38
 */
@SpringBootTest
public class MailTest {
    @Autowired
    private JavaMailSender javaMailSender;

    @Test
    void send() throws Exception {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,false);
        helper.setFrom("3190440042@qq.com","XM博客社区");
        helper.setTo(" 3826054959@qq.com");
        helper.setSubject("测试邮件发送");
        helper.setText("<h1>用户注册成功</h1>",true);
        javaMailSender.send(mimeMessage);
    }
}

