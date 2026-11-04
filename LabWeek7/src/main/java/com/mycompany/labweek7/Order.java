/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labweek7;

/**
 *
 * @author SILA SUDE
 */
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int nextOrderNumber = 1001;
    public static final double MIN_ORDER = 100.0;
    public static final double DELIVERY_FEE = 20.0;
    private static int completedOrders = 0;
    private static double totalRevenue = 0.0;

    private int orderNumber;
    private Customer customer;
    private List<MenuItem> items;
    private Coupon coupon;
    private boolean isCompleted;

    public Order(Customer customer) {
        this.orderNumber = nextOrderNumber++;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.coupon = null;
        this.isCompleted = false;
    }

    public void addItem(MenuItem item) throws InvalidQuantityException {
        for (MenuItem existingItem : items) {
            if (existingItem.getName().equalsIgnoreCase(item.getName())) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                return;
            }
        }
        items.add(new MenuItem(item.getName(), item.getPrice(), item.getQuantity()));
    }

    public void removeItem(String name) throws ItemNotFoundException {
        boolean removed = items.removeIf(item -> item.getName().equalsIgnoreCase(name));
        if (!removed) {
            throw new ItemNotFoundException("Item '" + name + "' not found in the order.");
        }
    }

    public void updateQuantity(String name, int newQuantity) throws ItemNotFoundException, InvalidQuantityException {
        for (MenuItem item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                item.setQuantity(newQuantity);
                return;
            }
        }
        throw new ItemNotFoundException("Item '" + name + "' not found in the order.");
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (MenuItem item : items) {
            subtotal += item.getTotalPrice();
        }
        return subtotal;
    }

    public List<MenuItem> getItems() {
        List<MenuItem> copy = new ArrayList<>();
        for (MenuItem item : items) {
            try {
                copy.add(new MenuItem(item.getName(), item.getPrice(), item.getQuantity()));
            } catch (InvalidQuantityException e) {
            }
        }
        return copy;
    }

    public void applyCoupon(Coupon coupon) {
        this.coupon = coupon;
    }

    public double checkout() throws MinimumOrderException, IllegalStateException {
        if (isCompleted) {
            throw new IllegalStateException("Order #" + orderNumber + " has already been checked out.");
        }

        double subtotal = getSubtotal();
        if (subtotal < MIN_ORDER) {
            throw new MinimumOrderException("Subtotal (" + subtotal + " TL) is less than the minimum order amount (" + MIN_ORDER + " TL).");
        }

        double discountAmount = 0.0;
        if (coupon != null && subtotal >= coupon.getMinSubtotal()) {
            discountAmount = subtotal * coupon.getDiscountRate();
        }

        double total = subtotal - discountAmount + DELIVERY_FEE;

        completedOrders++;
        totalRevenue += total;
        isCompleted = true;

        System.out.println("================ RECEIPT ================");
        System.out.println("Order Number    : " + orderNumber);
        System.out.println("Customer        : " + customer.getName());
        System.out.println("Address         : " + customer.getAddress());
        System.out.println("-----------------------------------------");
        for (MenuItem item : items) {
            System.out.println(" - " + item);
        }
        System.out.println("-----------------------------------------");
        System.out.println("Subtotal        : " + subtotal + " TL");
        System.out.println("Coupon Discount : -" + discountAmount + " TL");
        System.out.println("Delivery Fee    : " + DELIVERY_FEE + " TL");
        System.out.println("Total Amount    : " + total + " TL");
        System.out.println("=========================================\n");

        return total;
    }

    public static int getCompletedOrders() {
        return completedOrders;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public int getOrderNumber() {
        return orderNumber;
    }
}