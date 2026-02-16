package lab2;
import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        double product = 1;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                product *= arr[i];
                count++;
            }
        }

        if (count == 0) {
            System.out.println(0);
        } else {
            double geometricMean = Math.pow(product, 1.0 / count);
            System.out.printf("%.5f", geometricMean);
        }
    }
}
