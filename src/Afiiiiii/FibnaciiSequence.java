package Afiiiiii;

import java.util.Scanner;

public class FibnaciiSequence {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number: ");
	int N = sc.nextInt();
	
	int first = 0;
	int second = 1;
	
	if ( N >= 1) {
		System.out.print(first + " ");
	}
    if (N >= 2) {
    	System.out.print(second);
    }
    for (int i = 2; i < N; i++) {
    	int next = first + second;
    	System.out.print(" " + next);
    	first = second;
    	second = next;
    	
    }
   
	}
	
	}


