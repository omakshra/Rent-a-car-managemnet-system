package business.concretes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import business.abstracts.CustomerService;
import core.helpers.GetReservation;
import core.helpers.Slow;
import core.validations.DateValidator;
import core.validations.DriverLicenceValidator;
import core.validations.NameValidator;
import core.validations.TcNoValidator;
import entities.concretes.Customers;

public class CustomerManager extends CustomerService {

    // Customer-related: id, first name, last name, date of birth, driver’s licence issue date and phone information

    Customers customer = new Customers();

    MenuManager menuManager = new MenuManager();
    public List<Customers> customersNewList = new ArrayList<>();
    public static int counter = 1000;

    // Validations
    NameValidator nameValidator = new NameValidator();
    TcNoValidator tcNoValidator = new TcNoValidator();
    DateValidator dateValidator = new DateValidator();
    DriverLicenceValidator driverLicenceValidator = new DriverLicenceValidator();
    ReservationManager reservationManager = new ReservationManager();
    GetReservation reservationCard = new GetReservation();
    Scanner scanner = new Scanner(System.in);

    @Override
    public void register() {
        System.out.println("================================== CUSTOMER REGISTRATION =============================================\n");
        System.out.println("Welcome to the customer registration section");
        System.out.println("=================================================================================================");

        System.out.println("Please enter your first name: ");
        customer.setFirstName(nameValidator.isValidFirstName());

        System.out.println("Please enter your last name: ");
        customer.setLastName(nameValidator.isValidLastName());

        System.out.println("Please enter your ID number: ");
        customer.setTcNo(tcNoValidator.getValidTcNumber());

        System.out.println("Please enter your date of birth: ");
        customer.setBirthDate(dateValidator.getValidDate());

        System.out.println("Please enter the issue date of your driver’s licence: ");
        customer.setDriverLicenceDate(dateValidator.getValidDate());

        System.out.println();

        String message1 = "Your information is being checked for rental eligibility............";
        Slow.slowPrint(message1, 60);
        System.out.println();
        boolean driverLicenceValid =
                driverLicenceValidator.driverLicenceEligibility(customer.getBirthDate(), customer.getDriverLicenceDate());

        if (driverLicenceValid) {

            customer.setId(idMaker(customer.getTcNo()));

            counter++;
            System.out.println();
            System.out.println(customer);
            System.out.println();
            System.out.println("Customer has been added successfully...\n");
            reservationCard.addCustomerToList(customer);
            System.out.println();

            String s = "===> You are being redirected to the reservation confirmation section...\n";
            Slow.slowPrint(s, 30);
            System.out.println();
            reservationManager.reservationConfirmation();
        } else {

            System.out.println("Your information is not suitable for car rental!");

            System.out.println("========================================== !!!!! ==========================================");
            String message2 = "===> You are being redirected back to the vehicle selection section! \n";
            Slow.slowPrint(message2, 30);
            menuManager.getSelectionMenu();
        }
    }

    @Override
    public void addCustomerToNewList() {

        customersNewList.add(customer);
    }

    @Override
    public String idMaker(String number) {

        String suffix = "CUST";

        number = number.substring(number.length() - 3);

        return suffix + number + counter; // CUST1231000
    }

    // Create Id (first letter of brand + first character of model + model year + counter) ++
    // Enter customer-related id, first name, last name, date of birth, driver’s licence issue date and phone information ++
    // Check validations ++
    // Animation ++
    // Go to reservation confirmation section ++

}
