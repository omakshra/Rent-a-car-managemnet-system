package core.validations;

import java.util.Scanner;

public class NameValidator {

    Scanner scan = new Scanner(System.in);

    public String isValidFirstName() {
        String firstName = "";
        do {
            firstName = scan.nextLine().trim();
            String s = firstName.replaceAll("[a-zA-Z]", "");

            if (!s.isEmpty()) {
                System.out.println("You cannot enter characters other than letters...");
                System.out.println("Please try again: ");
            } else if (firstName.length() < 2 || firstName.length() > 20) {
                System.out.println("Your first name must contain at least 3 and at most 20 letters...");
                System.out.println("Please try again: ");
            } else {
                firstName = firstName.substring(0, 1).toUpperCase() + firstName.substring(1);
                break;
            }
        } while (true);

        return firstName;
    }

    public String isValidLastName() {
        Scanner scan = new Scanner(System.in);

        String lastName = "";
        do {
            lastName = scan.nextLine().trim();
            String s = lastName.replaceAll("[a-zA-Z]", "");
            if (!s.isEmpty()) {
                System.out.println("You cannot enter characters other than letters...");
                System.out.println("Please try again: ");
            } else if (lastName.length() < 2 || lastName.length() > 30) {
                System.out.println("Your last name must contain at least 3 and at most 30 letters...");
                System.out.println("Please try again: ");
            } else {
                lastName = lastName.substring(0, 1).toUpperCase() + lastName.substring(1);
                break;
            }

        } while (true);

        return lastName;
    }

}
