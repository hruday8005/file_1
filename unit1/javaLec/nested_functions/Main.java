//to do the nested 
class Outer {
    static int x = 10;
    int a=20;
     class Staticlass {
        void display() {
            int z=a+a;
            System.out.println("Value of x: " + );
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Outer.Staticlass obj = new Outer.Staticlass();
        obj.display();
    }
}
//output :
// Value of x: 10   
//------------------------------------------------------------------------------------------------
//to do the nested function
class Outer {
    int y = 20;
    static int x=10;
    class Inner {
        void display() {
            System.out.println("Value of y: " + y);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        Outer.x=40;
        outer.y=60;
        // System.out.println(Outer.x);
        inner.display();
    }
}
//output :
// Value of y: 60
//------------------------------------------------------------------------------------------------
//to do the nested function
class Outer {
    int x ;
    static int y;
    Outer (int a,int b ){
        x=a;
        y=b;
    }
    class Inner {
        void display() {
            System.out.println("Value ofx: y: " + x+" "+y);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Outer outer = new Outer(10,20);
        Outer.Inner inner = outer.new Inner();
        // inner.display();
        
        Outer outer1 = new Outer(30,40);
        Outer.Inner inner1 = outer1.new Inner();
        inner.display();
        inner1.display();
    }
}
//output :
// Value ofx: y: 10 40
// Value ofx: y: 30 40
//------------------------------------------------------------------------------------------------
//to anonumusu class with interface
interface Animal {
    void sound();
    default void temp1(){System.out.println("temp1");}
}

public class Main {
    public static void main(String[] args) {
        //annumus class creation
        Animal obj = new Animal() {
            public void sound() {
                System.out.println("Dog barks");
            }
        };
        obj.sound();
        //functional interface with lambda expression
        Animal obj1 = () -> System.out.println("Dog barks");
        obj1.sound();
        obj1.temp1();
    }
}
//output :
// Dog barks
// Dog barks
// temp1    