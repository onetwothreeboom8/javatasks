package lab2;

import java.util.Scanner;
/*Write a program that asks a user to input an integer n. The program should prompt the user to input n
integers and store them in an one-dimensional array. Then the program should output the minimum,
maximum and their indexes elements.
*/
public class task2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int min = arr[0];
        int maxIndex = 0;
        int minIndex = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
            if (arr[i] < min) {
                min = arr[i];
                minIndex = i;
            }
        }

        System.out.println("Max = " + max + ", index = " + maxIndex);
        System.out.println("Min = " + min + ", index = " + minIndex);
    }
}
