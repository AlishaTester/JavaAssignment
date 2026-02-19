package assignmentFolder;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//WAP to store the elements in a list and use .
//Iterate method to iterate the elements in forwards direction.
public class Assignment77 {
public static void main(String[] args) {
	List<String>a=new ArrayList<String>();
	a.add("1");a.add("2");a.add("3"); a.add("4");a.add("5");
Iterator<String>b	=a.iterator();
	while(b.hasNext()) {
		System.out.println(b.next());
	}
	
	
	
}
}
