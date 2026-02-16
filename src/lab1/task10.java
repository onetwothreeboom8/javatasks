package lab1;
import java.util.Scanner;
/* You have three-digit number. You need to check whether the any of digits of

these numbers are equal to 9. */
public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = n / 100;
        int b = (n / 10) % 10;
        int c = n % 10;

        if (a == 9 || b == 9 || c == 9) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}
