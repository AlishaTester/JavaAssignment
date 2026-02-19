package assignmentFolder;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
// 

	
//WAP to fetch keys and values of a map one by one
public class Assignment89 {
	public static void main(String[] args) {
		Map <Integer,String>a=new HashMap <Integer,String>();
		a.put(1, "alisha");a.put(2, "alisha2");
		
		a.putIfAbsent(3,"mayra");a.putIfAbsent(4,"mayra2");	
		System.out.println(a);
	Set<Entry<Integer,String>>	m=a.entrySet();
	System.out.println("iterating the values and keys");
	for(Entry<Integer,String>g:a.entrySet()) {
		System.out.println(g);
	}
	
	
	//Set<Integer>	l=a.keySet();
		for(Integer v:a.keySet()) {
			System.out.println(v);
		} 
		 //WAP to fetch values of a Map one by one
		for(String h:a.values()) {
			System.out.println(h);
		}//
}
}