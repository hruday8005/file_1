import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        int [] arr1 =createarray();
        int [] arr2 =createarray();
        printarray(arr1);
        printarray(arr2);
        
    }
    static int [] createarray(){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr= new int[n];
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        return arr;
    }
    static void printarray(int [] arr){
        for (int x: arr){
            System.out.print(x+" ");
        }System.out.println();
    }
}