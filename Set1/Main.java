

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Cost Price: ");
        double cp = sc.nextDouble();

        System.out.print("Enter Profit Percentage: ");
        double profit = sc.nextDouble();

        double sp = cp + (cp * profit / 100);

        System.out.println("Selling Price: " + sp);

        sc.close();
    }
}