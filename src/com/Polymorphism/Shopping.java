package com.Polymorphism;



class Customer {
    double calculateDiscount(double price) {
        return price * 0.05;
    }
}

class RegularCustomer extends Customer {
    @Override
    double calculateDiscount(double price) {
        return price * 0.10;
    }
}

class PremiumCustomer extends Customer {
    @Override
    double calculateDiscount(double price) {
        return price * 0.20;
    }
}

public class Shopping {
    public static void main(String[] args) {
        Customer obj;

        obj = new RegularCustomer();
        System.out.println("Regular Discount: " +
                           obj.calculateDiscount(1000));

        obj = new PremiumCustomer();
        System.out.println("Premium Discount: " +
                           obj.calculateDiscount(1000));
    }
}

