package com.abes.dao;

import java.util.List;

import com.abes.entity.Order;

public interface OrderDao {
    boolean addOrder(Order order, int customerId);
    Order viewOrderById(int orderId);
    List<Order> viewOrdersByCustomerName(String customerName);
}