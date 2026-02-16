package lab2;
/*Write a program that asks a user to input an integer n. The program should prompt the user to input n
integers and store them in an one-dimensional array. Then the program should swap the minimum with
maximum and output the array*/
import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        // Ввод массива
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        // Предположим, что первый элемент и есть min и max
        int minIndex = 0;
        int maxIndex = 0;

        // Ищем индексы min и max
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }

        // Меняем местами
        int temp = arr[minIndex];
        arr[minIndex] = arr[maxIndex];
        arr[maxIndex] = temp;

        // Вывод
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
