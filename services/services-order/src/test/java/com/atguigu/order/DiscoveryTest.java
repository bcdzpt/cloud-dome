package com.atguigu.order;

import com.alibaba.cloud.nacos.discovery.NacosServiceDiscovery;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

@SpringBootTest
public class DiscoveryTest {
    @Autowired
    DiscoveryClient discoveryClient;

    @Autowired
    NacosServiceDiscovery nacosServiceDiscovery;

    //两个都可以用来获取这些启动的端口的信息，一个是有spring提供，一个又nacos提供
    //两个调用的方法都是一样的

    @Test
    void discoveryClientTest(){
        //获取实例
        for (String service : discoveryClient.getServices()) {
            System.out.println("service = "+service);
            //获取详细信息
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            for (ServiceInstance instance : instances) {
                System.out.println("端口号port = "+instance.getPort()+"主机地址ip = "+instance.getHost());
            }
        }
    }
}
