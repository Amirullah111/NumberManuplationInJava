package Aamir;

import java.util.Scanner;

public class SmallestDigit {

public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number to find the smallest digit: ");
		int num = sc.nextInt();
		
		int min = Integer.MAX_VALUE;
		while (num != 0) {
			int rem = num % 10;
			if(rem < min) {
				min = rem;
			}
			num /=  10;
		}

		System.out.print("Minimum value is: " + min);
	}

}
