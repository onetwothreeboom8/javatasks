package lab1;
import java.util.Scanner;
/*Find the sum  */

public class task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double sum = 0.0;

        for (int i = 1; i <= n; i++) {
            sum += (double) i / (5 * i);
        }

        System.out.println(sum);
        sc.close();
    }
}
