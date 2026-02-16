package lab2;
import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] f1 = new int[n];

        for (int i = 0; i < f1.length; i++) {
            f1[i] = input.nextInt();
        }

        for (int i = 0; i < f1.length; i++) {
            if (f1[i] > 0) {
                System.out.print(f1[i] + " ");
            }
        }
    }
}
