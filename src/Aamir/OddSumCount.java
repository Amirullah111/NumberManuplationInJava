package Aamir;

import java.util.Scanner;

public class OddSumCount {

	public static void main(String[] args) {
		
			
					Scanner sc = new Scanner(System.in);
					System.out.print("Enter a range to print the Odd Number: ");
					int range = sc.nextInt();
					int sum = 0;
					int count = 0;
					System.out.print("Odd: ");
					
					for (int i = 1; i <= range; i++) {
						if(i % 2 != 0) {
							System.out.print(i + " ");
							sum += i;
							count++;
						}
						
					}
		        System.out.print("\nSum is: " + sum);
		        System.out.print("\nCount is: " + count);
			}

		}


