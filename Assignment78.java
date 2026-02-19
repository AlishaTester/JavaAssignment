package assignmentFolder;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

//WAP to store dala elements in a set and to iterate the elements of set
public class Assignment78 {
public static void main(String[] args) {
	Set<String>b=new HashSet<String>();
	b.add("alisha");
	b.add("123"); b.add("shaikh");
	Iterator<String>s=b.iterator();
	while(s.hasNext()) {
		System.out.println(s.next());
	}
	
}
}
