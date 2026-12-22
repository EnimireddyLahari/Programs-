package com.Thread;


class Restaurant {
    boolean foodReady = false;

    synchronized void waitForFood(String waiterName) {
        System.out.println(waiterName + ": Waiting for food.");

        while (!foodReady) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println(waiterName + ": Woke up. Collecting food.");
    }

    synchronized void prepareFood() {
        System.out.println("\nChef: Preparing food...");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        foodReady = true;

        System.out.println("Chef: Food is ready.");
        System.out.println("Chef: Notifying all waiters.\n");

        notifyAll();
    }
}

class Chef extends Thread {
    Restaurant restaurant;

    Chef(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public void run() {
        restaurant.prepareFood();
    }
}

class Waiter extends Thread {
    Restaurant restaurant;
    String customerName;

    Waiter(Restaurant restaurant, String name, String customerName) {
        super(name);
        this.restaurant = restaurant;
        this.customerName = customerName;
    }

    public void run() {
        restaurant.waitForFood(getName());

        if (!Thread.currentThread().isInterrupted()) {
            System.out.println(getName() +
                ": Serving food to " + customerName + ".");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        Waiter w1 = new Waiter(restaurant, "Waiter-1", "Customer-1");
        Waiter w2 = new Waiter(restaurant, "Waiter-2", "Customer-2");
        Waiter w3 = new Waiter(restaurant, "Waiter-3", "Customer-3");

        Chef chef = new Chef(restaurant);

        w1.start();
        w2.start();
        w3.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        chef.start();
    }
}
