package assignmentFolder;
//WAP to logically accommodate  2 or more exceptions in a single program.
public class assignment100 {
public static void main(String[] args) {
	
	try {
		int a=10;
		int b=0;
		//int c=a/b;
		int[] arr = {10, 20, 30};
		arr[4]=34;
		
	}catch(ArithmeticException e) {
		System.out.println("exception 1handled");
		e.printStackTrace();
	}catch(ArrayIndexOutOfBoundsException e2) {
		System.out.println("exception 2handled");
		e2.printStackTrace();
	}catch(Exception y) {
		y.printStackTrace();
	}finally {
		System.out.println("closing the connection to db");
	}
	
	
	
	
}
}
