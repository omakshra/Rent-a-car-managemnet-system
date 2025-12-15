package application.console.concretes;

import java.util.Scanner;

import business.concretes.CustomerManager;
import business.concretes.MenuManager;
import business.concretes.ReservationManager;

public class Start {

    public static void start() {

        Scanner inp = new Scanner(System.in);

        MenuManager menuManager = new MenuManager();
        CustomerManager customerManager = new CustomerManager();
        ReservationManager reservationManager = new ReservationManager();

        int select;

        do {
            System.out.println("========== WELCOME TO OUR RENT A CAR APPLICATION ==========\n");
            System.out.println("1-Vehicle Selection");
            System.out.println("2-Customer Registration");
            System.out.println("3-Confirm Reservation");
            //System.out.println("4-Cancel Customer Reservation");
            //System.out.println("5-Reservation List");
            //System.out.println("6-Vehicle List");
            System.out.println("0-Exit");

            select = inp.nextInt();

            switch (select) {
                case 1:
                    menuManager.getSelectionMenu();
                    break;
                case 2:
                    customerManager.register();
                    break;
                case 3:
                    reservationManager.reservationConfirmation();
                    break;
                case 4:
                    //cancel reservation
                    break;
                case 5:
                    //reservation list
                    break;
                case 6:
                    //vehicle list
                    break;
                case 0:
                    break;
                default:
                    System.out.println("You made an invalid entry!");
                    break;
            }

        } while (select != 0);

        System.out.println("Have a nice day, we look forward to seeing you again...");
    }

}
