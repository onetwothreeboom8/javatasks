package lab2;
import java.util.Scanner;

public class hw1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        int firstZero = -1;
        int lastZero = -1;

        // ищем первый и последний ноль
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                if (firstZero == -1) {
                    firstZero = i;
                }
                lastZero = i;
            }
        }

        int sum = 0;

        // если найдено минимум два нуля
        if (firstZero != -1 && firstZero != lastZero) {
            for (int i = firstZero + 1; i < lastZero; i++) {
                sum += arr[i];
            }
        }

        System.out.println(sum);
    }
}
