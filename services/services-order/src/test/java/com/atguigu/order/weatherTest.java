package com.atguigu.order;

import com.atguigu.order.feign.WeatherFeignClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class weatherTest {
    @Autowired
    WeatherFeignClient weatherFeignClient;

    @Test
    void testWeatherByPostCode() {
        String authorization = "APPCODE ab486cc837eb433ea439543658eeaf86";
        String postCode = "200000";

        String result = weatherFeignClient.getWeatherByPostCode(authorization, postCode);
        System.out.println("天气API返回结果: " + result);
    }
}
