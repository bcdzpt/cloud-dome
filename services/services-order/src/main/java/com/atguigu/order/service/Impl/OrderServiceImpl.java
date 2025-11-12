package com.atguigu.order.service.Impl;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.atguigu.entiy.Order;
import com.atguigu.entiy.Product;
import com.atguigu.order.feign.ProductFeignClient;
import com.atguigu.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    DiscoveryClient discoveryClient;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    LoadBalancerClient loadBalancerClient;


    @Autowired
    ProductFeignClient productFeignClient;

    //这个注释放在非controller层，进行保护
    //blockHandler使用这个进行兜底回调，也可以不管，会自动抛出异常，那时可由项目的全局异常处理来处理
    @SentinelResource(value = "createOrder",blockHandler ="createOrderFallback")
    @Override
    public Order createOrder(Long userId, Long productId) {
        //编程式
        //Product product1 = getProductFromRemoteWithBalanceAnnotation(productId);
        //响应式，使用openfeign
        Product product = productFeignClient.getProductById(productId);

        Order order = new Order();
        order.setId(1L);
        // 总金额=价格*数量
        BigDecimal price = product.getPrice();//价格
        int num = product.getNum();//数量
        order.setTotalAmount(price.multiply(new BigDecimal(num)));//总价
        order.setUserId(userId);
        order.setNickName("张三");
        order.setAddress("火星");
        // 远程查询商品列表
        order.setProductList(Arrays.asList(product));
        return order;
    }

    //兜底回调
    public Order createOrderFallback(Long productId, Long userId, BlockException e){
        Order order = new Order();
        order.setId(0L);
        order.setTotalAmount(new BigDecimal("0"));
        order.setUserId(userId);
        order.setNickName("未知用户");
        order.setAddress("异常信息："+e.getClass());
        return order;
    }


    //获取商品的ip和port
    public Product getProductFromRemote(Long productId) {
        //1、获取到商品服务所在的所有机器IP+port
        //通过对方的微服务名称，获取所有的实例
        List<ServiceInstance> instances = discoveryClient.getInstances("services-product");
        //拿到第一个实例的ip和port（端口）
        ServiceInstance instance = instances.get(0);
        //拼凑出url地址
        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/productId/"+productId;
        log.info("远程请求：{}",url);
        //发送远程请求
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    //完成负载均衡的获取商品服务
    public Product getProductFromRemoteWithBalance(Long productId) {
        //1、获取到商品服务所在的所有机器IP+port
        //通过对方的微服务名称，获取所有的实例
        ServiceInstance instance = loadBalancerClient.choose("services-product");
        //拿到第一个实例的ip和port（端口）

        //拼凑出url地址
        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/productId/"+productId;
        log.info("远程请求：{}",url);
        //发送远程请求
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    //基于注解的负载均衡
    public Product getProductFromRemoteWithBalanceAnnotation(Long productId) {
        //1、获取到商品服务所在的所有机器IP+port
        //通过对方的微服务名称，获取所有的实例

        //拿到第一个实例的ip和port（端口）
        //在restTemplate类上加上@LoadBalanced这个注释即可
        //拼凑出url地址
        String url = "http://services-product/productId/"+productId;
        log.info("远程请求：{}",url);
        //发送远程请求
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

}
