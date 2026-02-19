package assignmentFolder;

public class Finallyb {
public static void main(String[] args) {
	try {
		int a=10;
		int b=0;
		int c=a/b;
	}catch(ArithmeticException e) {
		System.out.println("handeled e1");
	}finally {
		System.out.println("i will alwaus execute");
	}
}
}
