
import java.util.Scanner;

public class Main4{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {10, -5, 0, 20, -8, 0};

        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {
                positive++;
            }
            else if (arr[i] < 0) {
                negative++;
            }
            else {
                zero++;
            }
        }

        System.out.println("Positive: " + positive);
        System.out.println("Negative: " + negative);
        System.out.println("Zeros: " + zero);
    }
}