//file handling in java to write the data and print it
import java.io.*;
import java.util.*;
public class Main
{
	public static void main(String[] args)throws Exception {
		System.out.println("Hello World");
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		FileWriter fw=new FileWriter("file.txt",true);
		fw.write(str);
		fw.flush();
		FileReader fr=new FileReader("file.txt");
		int ch;
		while((ch=fr.read())!=-1){
		    System.out.print((char)ch);
		}
	}
}
//output
//Hello World
//This is a file handling in java to write the data and print it