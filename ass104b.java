package assignmentFolder;
//runtime
public class ass104b extends assignment104  {
	void test(String name) {
		System.out.println("i am test3 from child class");
	}
	public static void main(String[] args) {
		ass104b b=new ass104b();
		b.test(null);
	}
}
