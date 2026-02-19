package assignmentFolder;

import java.util.ArrayList;

public class Assignment63 {
//WAP to merge two arraylist using a method with collection parameter.
	public static void main(String[] args) {
		ArrayList<Integer>b=new ArrayList<Integer>();
		b.add(1);
		b.add(2);b.add(3);
		System.out.println(b);

		ArrayList<Integer>b2=new ArrayList<Integer>();
		b2.addAll(b);
		System.out.println(b2);
	}
	
	
	
}
