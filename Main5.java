
import java.util.Scanner;

public class Main5{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int attempts = 3;
        int enteredPin;

        while (attempts > 0) {

            System.out.print("Enter ATM PIN: ");
            enteredPin = sc.nextInt();

            if (enteredPin == pin) {
                System.out.println("Access Granted");
                break;
            }
            else {
                attempts--;

                if (attempts > 0) {
                    System.out.println("Incorrect PIN");
                    System.out.println("Remaining Attempts: " + attempts);
                }
                else {
                    System.out.println("Account Temporarily Locked");
                }
            }
        }
    }
}