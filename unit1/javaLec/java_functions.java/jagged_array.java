//to print the jagged array
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        // System.out.println("Try programiz.pro");
        Scanner sc=new Scanner(System.in);
        int [][] arr=new int[3][];
        arr[0]=new int[3];
        arr[1]=new int[4];
        arr[2]=new int [2];
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[i].length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for (int []a: arr){
            for(int x: a){
                System.out.print(x+" ");
            }System.out.println();
        }
    }
}
//input :
// 1 2 3
// 4 5 6 7
// 8 9
//output :
// 1 2 3
// 4 5 6 7
// 8 9
----------------------------------87-----------------------------------------------------------------
//to print the 2d array
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int [][] arr=new int[2][4];
    for(int i=0;i<2;i++){
        for (int j=0;j<4;j++){
            arr[i][j]=sc.nextInt();
        }
    }
    int x=arr.length;
    System.out.println(x);
    for(int i=0;i<2;i++){
        for (int j=0;j<4;j++){
             int y=arr[i].length;
    // System.out.print(y);
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
    }
}
//input : // 1 2 3 4 // 5 6 7 8 //output : // 2 // 1 2 3 4 // 5 6 7 8
//----------------------------------------------------------------------------------------------------

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int [][] arr=new int [5][5];
     for (int i=0;i<5;i++){
         for(int j=0;j<5;j++){
             arr[i][j]=sc.nextInt();
         }
     }
     System.out.println("org array: ");
    
     for (int i=0;i<5;i++){
         for (int j=0;j<5;j++){
             if (arr[i][j]%2==0){
                 arr[i][j]=arr[i][j]*2;
             }
             else {
                int count=0;
                
                 for (int k=1;k<=arr[i][j];k++){
                     if(arr[i][j]%k==0){
                         count++;
                     }
                 }
                 if (count==2){
                     arr[i][j]=0;
                 }else {
                     arr[i][j]=arr[i][j]*3;
                 }
             }
             
         }
     }
      for (int i=0;i<5;i++){
         for(int j=0;j<5;j++){
            System.out.print(arr[i][j]+" ");
         }System.out.println();
     }
     
     
    }
}

// 1 2 3 4 5
// 6 7 8 9 0
// 5 4 3 2 1
// 8 7 6 5 4
// 2 4 5 3 8
// org array: 
// 3 4 0 8 0 
// 12 0 16 27 0 
// 0 8 0 4 3 
// 16 0 12 0 8 
4 8 0 0 16 
// -------------------------------------------------------------------------------------------------
//to replace the string in stded of another string 
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String original = sc.nextLine();
        String target = sc.nextLine();
        String replacement = sc.nextLine();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < original.length(); i++) {

            // check substring match
            if (i <= original.length() - target.length() &&
                original.substring(i, i + target.length()).equals(target)) {

                result.append(replacement);

                // skip matched characters
                i = i + target.length() - 1;
            }
            else {
                result.append(original.charAt(i));
            }
        }

        // output
        System.out.println(original);
        System.out.println(result.toString());
    }
}

//output :
// Hello, world! Hello, Java!
// Hello
// HiHello, world! Hello, Java!
// Hi, world! Hi, Java

// [[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]
//to uuse the super keyword
class Parent {
    int y = 10;
    void show(){
        System.out.println("This is the parent");
    }
}

class Child extends Parent {
    int x;
    Child(int b){
        this.x=b;
    }

    void show() {
        // System.out.println(super.y); // parent variable
        System.out.println(x);  
        System.out.println("Tis is the chaild");  
    }
}
class small extends Child{
    int z;
    small(int a,int b){
      
        // super.x=b;
        super(b);
          this.z=a;
    }
    void show(){
        super.show();
        System.out.println(z);  
        System.out.println("This is small");
    }
}

public class Main {
    public static void main(String[] args) {
        small obj = new small(10,20);
        obj.show();
    }
}
//output :
// 20
// This is the chaild
// 10
// This is small
//------------------------------------------------------------------------------------------------
//how to use the date, calender,interface
import java.util.Calendar;
//import java.util.Date;

interface test {
    void display(String str);
}

interface cal {
    double root(double d);
}

class Main {
    public static void main(String[] args) {

        test obj = System.out::println;
        obj.display("hello");

        cal c = Math::sqrt;
        System.out.println(c.root(25));

        Date d1 = new Date();
        System.out.println(d1);

        Calendar cale = Calendar.getInstance();
        System.out.println(cale.getTime());
        
    }
}