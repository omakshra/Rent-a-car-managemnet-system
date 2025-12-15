package core.validations;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import core.helpers.Slow;

public class DriverLicenceValidator {

    // Checks whether the driver’s licence is eligible for renting a car
    public boolean driverLicenceEligibility(LocalDate birthday, LocalDate licenceDay) {

        boolean isValid = false;

        int validBirthDate = (int) ChronoUnit.YEARS.between(birthday, LocalDate.now());
        int validLicenceDate = (int) ChronoUnit.YEARS.between(licenceDay, LocalDate.now());

        do {

            if (validBirthDate < 18 || validBirthDate > 100) {
                System.out.println("Please enter a valid age!");
                System.out.println("Try again: ");
                break;

            } else if (validLicenceDate < 3) {
                System.out.println("You must have at least 3 years of driving experience to rent a car!");
                System.out.println();
                break;
            } else {
                String message = "Your licence duration has been deemed suitable for renting a car.";
                Slow.slowPrint(message, 30);
                isValid = true;
                break;
            }

        } while (true);

        return isValid;
    }
}
