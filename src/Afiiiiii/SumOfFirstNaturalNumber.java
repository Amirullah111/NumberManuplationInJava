package Afiiiiii;

import java.util.Scanner;

public class SumOfFirstNaturalNumber {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = scan.nextInt();
		int sum = 0;
		 
		for (int i = 1; i <= n; i++) {
			sum += i;
			
		}
		System.out.print(sum);

	}

}
