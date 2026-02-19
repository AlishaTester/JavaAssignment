package assignmentFolder;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Assignment92 {
	public static void main(String[] args) {
		Map <Integer,String>a=new HashMap <Integer,String>();
		a.put(1, "alisha");a.put(2, "alisha2");
		
		a.putIfAbsent(3,"mayra");a.putIfAbsent(4,"mayra2");	
		System.out.println(a);
	Set<Entry<Integer,String>>n	=a.entrySet();
	Iterator<Entry<Integer,String>>j=n.iterator();
	while(j.hasNext()) {
		System.out.println(j.next());
	}
}
}