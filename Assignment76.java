package assignmentFolder;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

//WAP to store the elements in a List and iterate
//them in forward and backwards way
public class Assignment76 {
public static void main(String[] args) {
	List <String>a=new ArrayList<String>();
	//List <String>a2=(List)new ArrayList<String>();
	a.add("shaikh");
	a.add("ALISHA");
	a.add("MAYRA");
	ListIterator<String>b=a.listIterator();
	while(b.hasNext()) {
		System.out.println(b.next());
	}System.out.println("**********");
	
	while(b.hasPrevious()) {
		System.out.println(b.previous());
	}
}
}
