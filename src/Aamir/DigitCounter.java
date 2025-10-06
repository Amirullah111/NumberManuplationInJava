package Aamir;

import java.util.Scanner;

public class DigitCounter {
	
	public static void main(String[] args) {
		int count = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		
		while(num != 0) {
			count++; // 1  // 2  // 3 // 4
			num /= 10; //  num = num / 10 --> num = 1234 / 10 --> 123 --> num = 123 / 10 --> 12 --> num = 12 / 10 --> 1 --> num = 1 / 10 --> 0
		}
		System.out.println("Count is: " + count); // 4
	}
	}
