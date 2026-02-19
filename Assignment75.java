package assignmentFolder;

import java.util.ArrayList;
import java.util.ListIterator;

//WAP of ArrayList using .listIterator method to print the 
//objects in the forward iteration 
//as well as in backward iteration
public class Assignment75 {
public static void main(String[] args) {
	ArrayList<String>a=new ArrayList<String>();
	a.add(null);
	a.add("RIZA");
	a.add("UJEF");
	a.add("GUDDI");
	a.add("LATIF");
	ListIterator<String>h=a.listIterator();
	while(h.hasNext()) {
		System.out.println(h.next());
		
	}System.out.println("******************");
	while(h.hasPrevious()) {
		System.out.println(h.previous());
		
	}System.out.println("******************");
}
}
