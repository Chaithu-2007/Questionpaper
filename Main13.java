import java.util.Scanner;

public class Main13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {2, 7, 4, 5, 3, 8, 1};

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        System.out.println("Pairs are:");

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {

                    System.out.println("(" + arr[i] + ", " + arr[j] + ")");

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No pairs found");
        }
    }
}