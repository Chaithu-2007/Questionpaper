import java.util.Scanner;
import java.util.Arrays;

public class Main6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {1, 2, 3, 4, 5};

        System.out.println("Original array: " + Arrays.toString(arr));

        int temp = arr[4];

        for (int i = 4; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = temp;

        System.out.println("After rotating: " + Arrays.toString(arr));
    }
}