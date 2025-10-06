package Aamir;

public class Method2 {
//    
	    // Method 2: with input but no output
	    void add(int a, int b) {   // दो arguments लेगा
	        int sum = a + b;
	        System.out.println("Sum = " + sum);
	    }

	    public static void main(String[] args) {
	        // object बनाना पड़ेगा क्योंकि method static नहीं है
	        Method2 obj = new Method2();

	        // method call और arguments pass करना
	        obj.add(5, 7);
	   
	}

}

