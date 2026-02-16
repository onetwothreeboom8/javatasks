package lab1;
import  java.util.Scanner;

public class task13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double sum = 0.0;

        for (int i = 1; i <= n; i++) {
            sum += (double) i / (2 * i - 1);
        }

        System.out.printf("%.7f", sum);
        sc.close();
    }
}
