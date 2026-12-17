package com.inheritance;


class Product1 {
    int productId;
    String productName;
    double price;

    Product1(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }
}

class ElectronicProduct extends Product1 {
    int warrantyYears;

    ElectronicProduct(int productId, String productName,
                      double price, int warrantyYears) {
        super(productId, productName, price);
        this.warrantyYears = warrantyYears;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Warranty: " + warrantyYears + " years");
    }
}

public class Product{
    public static void main(String[] args) {
        ElectronicProduct obj =
            new ElectronicProduct(101, "Laptop", 55000, 2);

        obj.display();
    }
}
