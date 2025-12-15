package business.concretes;

import java.util.Scanner;

import business.abstracts.ReservationService;
import core.helpers.GetInvoice;
import core.helpers.GetReservation;
import core.helpers.IdMaker;
import core.helpers.Slow;
import core.validations.DateValidator;
import core.validations.PickUpReturnDateValidator;
import core.validations.TimeValidator;
import entities.abstracts.Cars;
import entities.abstracts.Users;
import entities.concretes.Reservation;

public class ReservationManager extends ReservationService implements IdMaker {

    // City to pick up, city to return, pick-up day and time, return day and time
    // Invoice

    public static int number = 1;
    Scanner scanner = new Scanner(System.in);

    Reservation reservation = new Reservation();

    ReservationCostCalculateManager costCalculateManager = new ReservationCostCalculateManager();
    DateValidator dateValidator = new DateValidator();
    PickUpReturnDateValidator pickUpDateValidator = new PickUpReturnDateValidator();
    TimeValidator timeValidator = new TimeValidator();
    GetReservation reservationCard = new GetReservation();
    GetInvoice getInvoice = new GetInvoice();

    public void reservationConfirmation() {
        System.out.println("================================== RESERVATION CONFIRMATION =============================================\n");
        System.out.println("Welcome to the reservation confirmation section!");
        System.out.println("=================================================================================================");

        System.out.println("Please enter the name of the city where you will pick up the car: ");
        reservation.setPickUpLocation(scanner.nextLine().toUpperCase());

        System.out.println("Please enter the date you will pick up the car (in Day/Month/Year format): ");
        reservation.setPickUpDate(pickUpDateValidator.getPickUpValidDate());

        System.out.println("Please enter the time you will pick up the car (in Hour:Minute format): ");
        reservation.setPickUpTime(timeValidator.getValidTime());
        // reservation.setPickUpTime(LocalTime.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("HH:mm")));

        System.out.println("Please enter the name of the city where you will return the car: ");
        reservation.setReturnLocation(scanner.nextLine().toUpperCase());

        System.out.println("Please enter the date you will return the car (in Day/Month/Year format): ");
        reservation.setReturnDate(pickUpDateValidator.getReturnValidDate());

        System.out.println("Please enter the time you will return the car (in Hour:Minute format): ");
        reservation.setReturnTime(timeValidator.getValidTime());
        // reservation.setReturnTime(LocalTime.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("HH:mm")));

        reservation.setReservationId(idMaker(String.valueOf(number)));
        number++;

        System.out.println("=========================================================================================================");
        String message = "Your reservation is being invoiced! \n";
        Slow.slowPrint(message, 100);
        System.out.println();

        reservationCard.addReservationToList(reservation);

        getInvoice.Invoice();

        // customer.setFirstName(nameValidator.isValidFirstName());
    }

    @Override
    public Cars car() {
        return null;
    }

    @Override
    public Users user() {
        return null;
    }

    @Override
    public String idMaker(String number) {

        String suffix = "INVOICE-0";

        return suffix + number; // INVOICE-01231000
    }
}
