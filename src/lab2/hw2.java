package lab2;
import java.util.Scanner;

public class hw2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        int m = input.nextInt();
        int index = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] == m) {
                index = i;
                break; // нашли — дальше искать смысла нет
            }
        }

        if (index == -1) {
            System.out.println("No");
        } else {
            System.out.println("Yes");
            System.out.println("Index:" + index);
        }
    }
}
