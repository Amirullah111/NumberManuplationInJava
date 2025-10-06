package Aamir;

public class Method3 {

    // Method 3: no input but return type
    int getNumber() {   // कोई argument नहीं, return type int
        int num = 50;
        return num;     // return करेगा 50
    }

    public static void main(String[] args) {
        // object बनाना पड़ेगा क्योंकि method static नहीं है
        Method3 obj = new Method3();

        // method call और return value store करना
        int result = obj.getNumber();

        // print करना
        System.out.println("Returned Number = " + result);
    }
}
