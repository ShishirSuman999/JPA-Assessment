package com.abes.dao;

import java.util.List;

import com.abes.entity.Customer;
import com.abes.entity.Order;

import jakarta.persistence.*;

public class OrderDaoImpl implements OrderDao {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("abes");

    @Override
    public boolean addOrder(Order order, int customerId) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Customer customer = em.find(Customer.class, customerId);
        order.setCustomer(customer);
        em.persist(order);
        tx.commit();
        em.close();
        return true;
    }

    @Override
    public Order viewOrderById(int orderId) {
        EntityManager em = emf.createEntityManager();
        Order order = em.find(Order.class, orderId);
        em.close();
        return order;
    }

    @Override
    public List<Order> viewOrdersByCustomerName(String customerName) {
        EntityManager em = emf.createEntityManager();
        String jpql = "FROM Order o INNER JOIN FETCH o.customer c where c.customerName=?1";
        TypedQuery<Order> query = em.createQuery(jpql, Order.class);
        query.setParameter(1, customerName);
        List<Order> orders = query.getResultList();
        em.close();
        return orders;
    }
}