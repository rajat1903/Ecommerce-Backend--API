package com.ecommerce.service;

import com.ecommerce.model.Order;
import java.util.List;

public interface OrderService {
    Order placeOrder(Long userId, String shippingDetails);

    List<Order> getUserOrders(Long userId);
}
