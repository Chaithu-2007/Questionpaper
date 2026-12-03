import java.util.Scanner;

public class Main11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {12, 35, 1, 10, 34, 35};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            }
            else if (arr[i] > second && arr[i] != largest) {
                second = arr[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second largest element does not exist");
        }
        else {
            System.out.println("Second Largest: " + second);
        }
    }
}