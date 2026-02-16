package lab1;
import java.util.Scanner;
/*You have three-digit number. You need to check whether the multiply of digits of

these numbers are three-digit or not.
 */
public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = n / 100;
        int b = (n / 10) % 10;
        int c = n % 10;

        int product = a * b * c;

        if (product >= 100 && product <= 999) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}
