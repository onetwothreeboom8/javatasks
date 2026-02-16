package lab2;
import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        long product = 1;   // лучше long, вдруг число станет большим
        boolean hasNonZero = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                product *= arr[i];
                hasNonZero = true;
            }
        }

        // если все были нули
        if (hasNonZero) {
            System.out.println(product);
        } else {
            System.out.println(0);
        }
    }
}
