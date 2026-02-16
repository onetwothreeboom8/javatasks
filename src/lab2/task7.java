package lab2;
import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        int m = input.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > m) {
                count++;
            }
        }

        System.out.println(count);
    }
}
