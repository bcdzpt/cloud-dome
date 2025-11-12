package com.atguigu.order.controller;

import com.atguigu.entiy.Product;
import com.atguigu.order.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    @Autowired
    ProductService productService;


    //查询商品方法
    @GetMapping(value = "/productId/{id}")
    public Product getProductById(@PathVariable("id") Long productId,
            HttpServletRequest request) {//从feign配置的拦截器中获取订单请求商品服务时在请求头放入的xtoken
        String header = request.getHeader("X-token");
        System.out.println("head:"+header);
        System.out.println("被调用了");
        Product product = productService.getProductById(productId);
        return product;
    }
}
