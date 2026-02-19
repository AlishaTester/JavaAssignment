package assignmentFolder;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Assignment79 {
public static void main(String[] args) {
	//WAP to store String objects in a set and iterate the elements of SET.
	Set<String>n=new HashSet<String>();
	n.add("aaa");
	n.add("bbb");
	Iterator<String>b=n.iterator();
	while(b.hasNext()) {
		System.out.println(b.next());
	}
}
}
