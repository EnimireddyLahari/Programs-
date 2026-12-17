package com.customException;

import java.util.Scanner;

// Custom Exception
class NoSeatsAvailableException extends Exception {
    NoSeatsAvailableException(String msg) {
        super(msg);
    }
}

public class TicketBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int availableSeats = 5;

        System.out.println("Enter number of tickets:");
        int tickets = sc.nextInt();

        try {
            if (tickets > availableSeats) {
                throw new NoSeatsAvailableException(
                    "Sorry! No sufficient seats available.");
            }

            availableSeats = availableSeats - tickets;

            System.out.println("Booking Successful!");
            System.out.println("Tickets booked: " + tickets);
            System.out.println("Remaining seats: " + availableSeats);

        } 
        catch (NoSeatsAvailableException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
