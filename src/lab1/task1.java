package lab1;
/*6) You have three-digit number n. Change the order second and third digit.
*/

import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int first = n / 100;
        int second = (n / 10) % 10;
        int third = n % 10;

        int result = first * 100 + third * 10 + second;

        System.out.println(result);
        sc.close();
    }
}

