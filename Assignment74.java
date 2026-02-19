package assignmentFolder;

import java.util.ArrayList;
import java.util.ListIterator;

//WAP using .iterator method to print the objects in the forward iteration
public class Assignment74 {
public static void main(String[] args) {
	ArrayList<String>a=new ArrayList<String>();
	a.add("RIZA");
	a.add("UJEF");
	a.add("GUDDI");
	a.add("LATIF");
	ListIterator<String>b=a.listIterator();
	while(b.hasNext()) {
		System.out.println(b.next());
	}
	
}
}
