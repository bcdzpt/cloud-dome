package com.atguigu.order;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@SpringBootTest
public class LoadbalancerTest {

    @Autowired
    private LoadBalancerClient loadBalancerClient;

    @Test
    void test(){
        //使用instances的get方法调用，无法 实现负载均衡，还需要额外算法
        //使用这个方法获取服务名称下的所有服务，就可以实现负载均衡
        ServiceInstance choose = loadBalancerClient.choose("services-product");
    }
}
