package Aamir;

import java.util.Scanner;

public class AramstrongNumber {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Armstrong Number: ");
		int num = scan.nextInt();
		int  count = findDigitCount(num);	
		int sum = findSum(num, count);
		if  (sum ==  num) {
			System.out.println(num + " it is an Armstrong Number: ");
		} else {
			System.out.println(num + " it is not a Armstrong number: ");
		}

	}
	static int findDigitCount(int num) {
		
		int count = 0;
		while( num > 0) {
			num /= 10;
			count++;
		}
		return count;
	}
    static int findPower(int digit, int count) {
    	int result = (int)Math.pow(digit, count);
    	return result;
    }
    static  int findSum(int num, int count) {
    	int sum = 0;
    	while (num > 0) {
    		int digit = num % 10;
    		int power = findPower(digit, count);
    		sum = sum + power;
    		num /= 10;
    	}
    	return sum;
    }
}
