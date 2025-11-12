package com.atguigu.order.controller;

import com.atguigu.entiy.Order;
import com.atguigu.order.properties.OrderProperties;
import com.atguigu.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RefreshScope//对配置的值进行动态刷新
@RestController
public class OrderController {
    @Autowired
    OrderService orderService;

    //统一管理之后，只需要注入即可使用
    @Autowired
    OrderProperties orderProperties;

    //统一存放到properties类中
//    @Value("${order.timeout}")
//    String orderTimeout;
//    @Value("${order.auto-confirm}")
//    String orderautoconfirm;


//    @GetMapping("/config")
//    public String config(){
//        return orderTimeout+"    "+orderautoconfirm;
//    }

    @GetMapping("/config")
    public String config(){
        return orderProperties.getTimeout()+"    "+orderProperties.getAutoConfirm()+"    "+orderProperties.getXx();
    }

    @GetMapping(value = "/create")
    public Order createOrder(@RequestParam("userId") Long userId, @RequestParam("productId") Long productId) {
        Order order = orderService.createOrder(userId, productId);
        return order;
    }

    //假设为秒杀创建订单
    @GetMapping(value = "/seckill")
    public Order seckill(@RequestParam("userId") Long userId, @RequestParam("productId") Long productId) {
        Order order = orderService.createOrder(userId, productId);
        order.setId(Long.MAX_VALUE);
        return order;
    }

    @GetMapping("/writeDb")
    public String writeDb(){
        return "writeDb success......";
    }

    @GetMapping("/readDb")
    public String readDb(){
        return "readDb success......";
    }
}
