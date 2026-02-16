package lab2;
import java.util.Scanner;

public class hw3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        if (n < 2) {
            System.out.println("No second largest element");
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        Integer max = null;
        Integer secondMax = null;

        for (int i = 0; i < n; i++) {

            if (max == null || arr[i] > max) {
                secondMax = max;
                max = arr[i];

            } else if (arr[i] != max && (secondMax == null || arr[i] > secondMax)) {
                secondMax = arr[i];
            }
        }

        if (secondMax == null) {
            System.out.println("No second largest element");
        } else {
            System.out.println(secondMax);
        }
    }
}
