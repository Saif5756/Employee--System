package com.Seif.Employee.System.Config;

import feign.codec.Encoder;
import feign.form.spring.SpringFormEncoder;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cloud.openfeign.support.FeignHttpMessageConverters;
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KeyclokafeignConfig {

    @Bean
    public Encoder feignFormEncoder(
            ObjectProvider<FeignHttpMessageConverters> messageConverters) {

        return new SpringFormEncoder(
                new SpringEncoder(messageConverters)
        );
    }
}