package Aamir;

import java.util.Scanner;

public class NEvenNumber {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter a range to print the even Number: ");
			int range = sc.nextInt();
			int sum = 0;
			int count = 0;
			System.out.print("Even: ");
			
			for (int i = 1; i <= range; i++) {
				if(i % 2 == 0) {
					System.out.print(i + " ");
					sum += i;
					count++;
				}
				
			}
        System.out.print("\nSum is: " + sum);
        System.out.print("\nCount is: " + count);
	}

}
