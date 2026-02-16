package lab1;
import java.util.Scanner;
/*Find average and the quantity of numbers before 0.
 */

public class task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        double sum = 0;

        while (true) {
            int x = sc.nextInt();
            if (x == 0) {
                break;
            }
            sum += x;
            count++;
        }

        double average = sum / count;

        System.out.printf("%d, %.6f", count, average);
        sc.close();
    }
}
