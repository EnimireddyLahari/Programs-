package com.Polymorphism;


class AreaCalculator {

    int area(int side) {
        return side * side;
    }

    int area(int length, int breadth) {
        return length * breadth;
    }

    double area(double radius) {
        return 3.14 * radius * radius;
    }
}

public class Area {
    public static void main(String[] args) {
        AreaCalculator obj = new AreaCalculator();

        System.out.println("Square Area: " + obj.area(5));
        System.out.println("Rectangle Area: " + obj.area(5, 10));
        System.out.println("Circle Area: " + obj.area(5.0));
    }
}

