package lab1;

/*Find the sum of first and last digit of the number.
 */

import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        int lastDigit = (int)(n % 10);

        while (n >= 10) {
            n = n / 10;
        }

        int firstDigit = (int)n;

        int sum = firstDigit + lastDigit;
        System.out.println(sum);

        sc.close();
    }
}
