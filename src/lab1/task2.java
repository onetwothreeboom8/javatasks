package lab1;
/*Calculate the purchase price with the discount. 5% discount is provided

if the purchase amount more than 5000 tenge and 10% if more than 10000

Tenge. */
import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int amount = sc.nextInt();
        double finalPrice;

        if (amount > 10000) {
            finalPrice = amount * 0.9;
        } else if (amount > 5000) {
            finalPrice = amount * 0.95;
        } else {
            finalPrice = amount;
        }

        System.out.println((int) finalPrice);
        sc.close();
    }
}
