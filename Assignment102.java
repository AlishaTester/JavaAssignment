package assignmentFolder;
//WAP on exception handling using nested try catch blocks
public class Assignment102 {
public static void main(String[] args) {
	try {
		int a[]= {10,20,30};
	try {
		int b=10;
		int c=0;
		int v=b/c;
		
	}catch(ArithmeticException e) {
		e.printStackTrace();
		System.out.println("ineer catch handling exception");
	}
System.out.println(a[8]);
	
	}catch(ArrayIndexOutOfBoundsException j) {
		j.printStackTrace();
		System.out.println("outer catch handling exception");
	}System.out.println("program running");
}
}
