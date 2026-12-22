
package com.Thread;

class FoodCounter {

    int foodQuantity = 0;

    synchronized void collectFood(String customerName) {

        System.out.println(customerName +
                ": Checking food availability.");

        while (foodQuantity == 0) {

            System.out.println(customerName +
                    ": Food is unavailable. Waiting...\n");

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println(customerName +
                ": Food is available.");

        foodQuantity--;

        System.out.println(customerName +
                ": Collected one food item.");

        System.out.println("Remaining food: " +
                foodQuantity + "\n");
    }

    synchronized void addFood(int quantity) {

        System.out.println("Chef: Preparing food.");

        foodQuantity += quantity;

        System.out.println("Chef: Added " + quantity +
                " food items to counter.");

        System.out.println("Chef: Notifying all customers.\n");

        notifyAll();
    }
}

class Cheffs extends Thread {

    FoodCounter counter;

    Cheffs(FoodCounter counter) {
        this.counter = counter;
    }

    public void run() {

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        counter.addFood(3);
    }
}

class Customer extends Thread {

    FoodCounter counter;

    Customer(FoodCounter counter, String name) {
        super(name);
        this.counter = counter;
    }

    public void run() {
        counter.collectFood(getName());
    }
}

public class FoodCourts {

    public static void main(String[] args) {

        FoodCounter counter = new FoodCounter();

        Customer c1 = new Customer(counter, "Customer-1");
        Customer c2 = new Customer(counter, "Customer-2");
        Customer c3 = new Customer(counter, "Customer-3");
        Customer c4 = new Customer(counter, "Customer-4");
        Customer c5 = new Customer(counter, "Customer-5");

        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        Cheffs chef = new Cheffs(counter);
        chef.start();
    }
}
