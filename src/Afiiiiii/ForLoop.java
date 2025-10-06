package Afiiiiii;

public class ForLoop {

	public static void main(String[] args) {
//		System.out.println("Using for loop");
//	for (int i = 1;  i <= 5; i++) {
//		System.out.println(i);
//	}
//	System.out.println("Using while loop");
//	int i = 1;
//    while (i <= 5) {
//    	System.out.println(i);
//    	i++;
//    	
//    }
//    System.out.println("Using do while");
//    
//    int j = 1;
//    do {
//    	System.out.println(j);
//    	j++;
//    } while (j <= 5);
		
//    
		for (int i = 5; i >= 2; i--) {
			for (int j = 5; j >= i; j--) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}

}
