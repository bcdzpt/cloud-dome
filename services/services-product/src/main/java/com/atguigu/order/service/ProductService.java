package com.atguigu.order.service;

import com.atguigu.entiy.Product;

public interface ProductService {
    //查询商品
    Product getProductById(Long productId);
}
