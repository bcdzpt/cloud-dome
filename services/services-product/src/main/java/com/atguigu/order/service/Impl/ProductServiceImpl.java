package com.atguigu.order.service.Impl;

import com.atguigu.entiy.Product;
import com.atguigu.order.service.ProductService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;


@Service
public class ProductServiceImpl implements ProductService {
    //查询
    @Override
    public Product getProductById(Long productId) {

//        try {
//            Thread.sleep(10000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            throw new RuntimeException("线程被中断", e);
//        }

        Product product = new Product();
        product.setId(productId);
        product.setPrice(new BigDecimal("99"));
        product.setProductName("苹果-" + productId);
        product.setNum(11);

        return product;
    }
}
