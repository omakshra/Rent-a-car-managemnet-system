package core.validations;

import java.util.Scanner;

public class TcNoValidator {

    public String getValidTcNumber() {

        Scanner scanner = new Scanner(System.in);
        String tcNo = "";

        do {
            tcNo = scanner.next();
            String x = tcNo.replaceAll("[\\d]", "");

            if (!x.isEmpty()) {
                System.out.println("Do not enter characters other than digits!");
                System.out.println("Please try again");
            }
            else if (tcNo.length() != 11) {
                System.out.println("The ID number must consist of 11 digits");
                System.out.println("Please try again");
            }
            else {
                break;
            }

        } while (true);

        return tcNo;
    }

}
