package assignmentFolder;

public class assignment104 {
	//compile time
	void test(int a) {
		System.out.println("i am test1");
	}
	void test(int a,float e) {
		System.out.println("i am test2");
	}
	void test(String name) {
		System.out.println("i am test3");
	}
public static void main(String[] args) {
	assignment104 v=new assignment104();
	v.test(1, 2.34f);
	v.test(6);
	v.test("alisha");
}

}
