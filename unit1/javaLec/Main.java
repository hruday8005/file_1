package javaLec;
import javaLec.month.Feb;


class Mon {
    static public void main() {
        System.out.println("This is a test class.");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Jan janObj = new Jan();
        janObj.greetJan();
        // Feb.greetFeb();
        
        Mon.main();
    
        Feb.greetFeb();
    }
}
