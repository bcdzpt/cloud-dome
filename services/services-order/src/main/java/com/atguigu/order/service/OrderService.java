package com.atguigu.order.service;

import com.atguigu.entiy.Order;

public interface OrderService {
    Order createOrder(Long userId, Long productId);
}
