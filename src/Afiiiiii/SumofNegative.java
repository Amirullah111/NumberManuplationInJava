package Afiiiiii;

import java.util.Scanner;

public class SumofNegative {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number;
        int sum = 0;

        do {
            System.out.print("Enter a number: ");
            number = scan.nextInt();

            if (number >= 0) {
                sum += number;
            }
        } while (number >= 0);

        System.out.println("Sum of all non-negative numbers: " + sum);
    }
}
