/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.labweek7;

/**
 *
 * @author SILA SUDE
 */
public class LabWeek7 {

    public static void main(String[] args) {
        Customer customer1 = new Customer("Ahmet Yılmaz", "05551234567", "Talas Cad. No:12", "Talas", "Kayseri");
        Customer customer2 = new Customer("Ayşe Kaya", "05329876543", "Sivas Cad. No:45", "Melikgazi", "Kayseri");

        Coupon validCoupon = new Coupon("SAVE20", 0.20, 150.0); 
        Coupon highMinCoupon = new Coupon("BIGDEAL", 0.30, 500.0);

        System.out.println("=== 1. ORDER CREATION TEST ===");
        Order order1 = new Order(customer1);
        Order order2 = new Order(customer2);
        System.out.println("Order 1 Number : " + order1.getOrderNumber());
        System.out.println("Order 2 Number : " + order2.getOrderNumber());

        System.out.println("\n=== 2. ITEM MANAGEMENT & EXCEPTIONS TEST ===");
        try {
            MenuItem burger = new MenuItem("Burger", 80.0, 1);
            order1.addItem(burger);
            order1.addItem(new MenuItem("Burger", 80.0, 1));
            order1.addItem(new MenuItem("Fries", 30.0, 1));
            order1.addItem(new MenuItem("Soda", 20.0, 1));

            order1.updateQuantity("Fries", 2); 
            order1.removeItem("Soda");

            System.out.println("\n-> Testing InvalidQuantityException:");
            order1.updateQuantity("Burger", -1);

        } catch (InvalidQuantityException e) {
            System.out.println("Caught Exception successfully: " + e.getMessage());
        } catch (ItemNotFoundException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        try {
            System.out.println("\n-> Testing ItemNotFoundException:");
            order1.removeItem("NonExistentPizza");
        } catch (ItemNotFoundException e) {
            System.out.println("Caught Exception successfully: " + e.getMessage());
        }

        System.out.println("\n=== 3. CHECKOUT & COUPONS TEST ===");
        try {
            order2.addItem(new MenuItem("Coffee", 40.0, 1));
            System.out.println("-> Testing MinimumOrderException:");
            order2.checkout();
        } catch (MinimumOrderException e) {
            System.out.println("Caught Exception successfully: " + e.getMessage());
        } catch (InvalidQuantityException e) {
            e.printStackTrace();
        }

        try {
            order2.addItem(new MenuItem("Cake", 70.0, 1));
            order2.applyCoupon(highMinCoupon);
            order2.checkout();

            order1.applyCoupon(validCoupon); 
            order1.checkout();

            order1.checkout();
        } catch (MinimumOrderException | InvalidQuantityException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Caught Exception successfully (Already completed): " + e.getMessage());
        }

        System.out.println("\n=== 4. STATIC STATISTICS TEST ===");
        System.out.println("Completed Orders : " + Order.getCompletedOrders());
        System.out.println("Total Revenue    : " + Order.getTotalRevenue() + " TL");
    }
}    
