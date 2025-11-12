package com.atguigu.order.feign;

import com.atguigu.entiy.Product;
import com.atguigu.order.feign.fallback.ProductFeignClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(value = "services-product",fallback = ProductFeignClientFallback.class)//说明这是一个feign客户端，通过value指定调用的服务
//fallback指定兜底数据
public interface ProductFeignClient {

    //在feign里面表示发送一个get请求
    //表示把参数放入路径里面，使用RequestHeader表示放入请求头，RequestBody放入请求体
    @GetMapping("/productId/{id}")
    //product请求之后接受的json数据转化为product格式
    Product getProductById(@PathVariable("id") Long id);


}
