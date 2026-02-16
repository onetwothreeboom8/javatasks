package lab1;
/*8) You need to find sum of n!!. */
import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            int doublefactorial = 1;

            if( i % 2 == 0) {
                for (int j = 2; j <= i; j += 2) {
                    doublefactorial = doublefactorial * j;
                }
            }
            else{
                for (int j = 1; j <= i; j += 2) {
                    doublefactorial = doublefactorial * j;
                }
            }
            sum = sum + doublefactorial;
        }
        System.out.println(sum);
        sc.close();
    }
}
