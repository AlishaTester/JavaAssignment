package assignmentFolder;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class assignment101 {
	void inputatrun() {
		
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=s.nextInt();
		int a[]=new int[size];
		for (int i=0;i<a.length;i++) {
			System.out.println("enter element at index"+i);
			a[i]=s.nextInt();
		}System.out.println(Arrays.toString(a));
	}
public static void main(String[] args) {
	try {
	assignment101 b=new assignment101();
	b.inputatrun();
	}catch(InputMismatchException e) {
		e.printStackTrace();
		System.out.println("exception 1 handled");
	}catch(NegativeArraySizeException b) {
		b.printStackTrace();
		System.out.println("exception 2 handledd");
	}finally {
		System.out.println("ending program");
	}
	

}
}
