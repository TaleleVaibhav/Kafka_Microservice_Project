package com.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
public class EmailConfiguration {

    @Autowired
    private ProviderConfiguration providerConfiguration;

    
    @Bean
    public JavaMailSender mailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        
        // Set the default port if null
        Integer port = providerConfiguration.getPort();
        if (port == null) {
            port = 587;  // Default SMTP port
        }
        
        mailSender.setPort(port);
        // other configurations...
        
        return mailSender;
    }

}
