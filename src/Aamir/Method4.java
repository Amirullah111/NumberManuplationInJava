package Aamir;

public class Method4{

    // Method 4: with input and with output
    int multiply(int a, int b) {   // दो inputs और int return करेगा
        return a * b;              // result return कर देगा
    }

    public static void main(String[] args) {
        // object बनाना पड़ेगा क्योंकि method static नहीं है
        Method4 obj = new Method4();

        // method call और return value store करना
        int result1 = obj.multiply(5, 4);
        int result2 = obj.multiply(7, 3);

        // print करना
        System.out.println("Result 1 = " + result1);
        System.out.println("Result 2 = " + result2);
    }
}
