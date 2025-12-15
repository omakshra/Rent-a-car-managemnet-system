package core.validations;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DateValidator {

    public LocalDate getValidDate() {

        Scanner scanner = new Scanner(System.in);
        LocalDate date = null; // LocalDate.now();
        int day, month, year;
        System.out.println("Please enter your date as day / month / year (31/01/2021)");
        boolean isDigit;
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
        } while (isDigit);

        return date;
    }
}
