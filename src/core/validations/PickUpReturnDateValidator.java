package core.validations;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

import entities.concretes.Reservation;

public class PickUpReturnDateValidator {

    boolean isDigit;
    LocalDate temporalDate;

    // In the reservation process, the date when the customer picks up the car cannot be earlier than today
    public LocalDate getPickUpValidDate() {

        LocalDate date = null;

        Scanner scanner = new Scanner(System.in);
        int day, month, year;
        System.out.println("Please enter the date you will pick up the car as day / month / year (31/01/2021)");

        do {
            isDigit = false;

            System.out.print(" day: ");
            try {
                day = scanner.nextInt();
                System.out.print(" month: ");
                month = scanner.nextInt();
                System.out.print(" year: ");
                year = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("The values you entered must be digits.");
                scanner.nextLine();
                isDigit = true;
                continue;
            }
            try {
                date = LocalDate.of(year, month, day);
            } catch (Exception e) {
                System.out.println("Please enter a valid date.");
                isDigit = true;
            }

            if (date != null && date.isBefore(LocalDate.now())) {
                System.out.println("The reservation date cannot be before today!");
                isDigit = true;
            }

        } while (isDigit);
        temporalDate = date;
        return date;
    }

    public LocalDate getReturnValidDate() {

        Reservation reservation = new Reservation();

        LocalDate returnDate = null;
        Scanner scanner = new Scanner(System.in);
        int day, month, year;
        System.out.println("Please enter the date you will return the car as day / month / year (31/01/2021)");

        do {
            isDigit = false;

            System.out.print(" day: ");
            try {
                day = scanner.nextInt();
                System.out.print(" month: ");
                month = scanner.nextInt();
                System.out.print(" year: ");
                year = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("The values you entered must be digits.");
                scanner.nextLine();
                isDigit = true;
                continue;
            }
            try {
                returnDate = LocalDate.of(year, month, day);
            } catch (Exception e) {
                System.out.println("Please enter a valid date.");
                isDigit = true;
            }

            try {
                if (temporalDate.isBefore(returnDate)) {
                    isDigit = false;
                }
            } catch (Exception e) {
                System.out.println("The return date cannot be before the reservation date!");
                isDigit = true;
            }

        } while (isDigit);

        return returnDate;
    }

//    public static void main(String[] args) {
//        getPickUpValidDate();
//        getReturnValidDate(getPickUpValidDate());
//    }
}
