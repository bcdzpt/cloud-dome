package com.atguigu.order.config;

import feign.Logger;
import feign.RetryableException;
import feign.Retryer;
import feign.template.Template;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration
public class OrderConfig {
    //@LoadBalanced第二种实现负载均衡的方法，只需要在restTemplate上加上这个注解即可

    @LoadBalanced
    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }

    //开启openfeign日志功能
    //日志全记录组件
    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    //连接重试机制，feign本身的是不会重连的，借助以下方法实现重试连接
    //default是默认的按照100毫秒为间隔，乘以1.5为增量，重试5次，

   // @Bean
    Retryer retryer() {
        return new Retryer.Default();
    }


}
