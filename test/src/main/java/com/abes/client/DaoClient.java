package com.abes.client;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.abes.dao.OrderDao;
import com.abes.dao.OrderDaoImpl;
import com.abes.entity.Order;

public class DaoClient {

    static OrderDao dao = new OrderDaoImpl();
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        String opt = null;
        do {
            System.out.println("1-ADD, 2--VIEW BY ORDER ID, 3--VIEW BY CUSTOMER NAME");
            int mtype = scan.nextInt();
            processMenu(mtype);
            System.out.println("press y to continue");
            opt = scan.next();
        } while (opt.equalsIgnoreCase("y"));
    }

    public static void processMenu(int mtype) {
        switch (mtype) {
            case 1:
                addOrder();
                break;
            case 2:
                viewOrderByOrderID();
                break;
            case 3:
                viewOrdersByCustName();
                break;
            default:
                System.out.println("Invalid option");
        }
    }

    public static void addOrder() {
        System.out.println("Enter Order Date (yyyy-mm-dd)");
        String date = scan.next();
        System.out.println("Enter Order Amount");
        double amt = scan.nextDouble();
        System.out.println("Enter Customer ID");
        int cid = scan.nextInt();
        Order order = new Order();
        order.setOrderDate(LocalDate.parse(date));
        order.setOrderAmt(amt);
        try {
            dao.addOrder(order, cid);
            System.out.println("Order added successfully");
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static void viewOrderByOrderID() {
        System.out.println("Enter Order ID");
        int id = scan.nextInt();
        Order order = dao.viewOrderById(id);
        System.out.println(order);
    }

    public static void viewOrdersByCustName() {
        System.out.println("Enter Customer Name");
        String name = scan.next();
        List<Order> orders = dao.viewOrdersByCustomerName(name);
        orders.forEach(System.out::println);
    }
}