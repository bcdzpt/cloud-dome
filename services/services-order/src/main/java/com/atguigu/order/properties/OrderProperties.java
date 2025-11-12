package com.atguigu.order.properties;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
@Component
@ConfigurationProperties(prefix = "order")//批量绑定配置，不需要@RefreshScope就可以实现自动刷新
@Data
public class OrderProperties {
        String timeout;

        String autoConfirm;

        String xx;

        @PostConstruct
        public void init() {
                System.out.println("Loaded OrderProperties: " + this);
        }
}
