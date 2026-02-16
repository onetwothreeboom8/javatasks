package lab1;
import java.util.Scanner;
/*You have a three digit natural number n. You need to check whether the sum of digits of this number

is two digit number or not. */

public class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = n / 100;
        int b = (n / 10) % 10;
        int c = n % 10;
        int sum = a + b + c;

        if (sum >= 10 && sum <= 99) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}
