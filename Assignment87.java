package assignmentFolder;

import java.util.HashMap;
import java.util.Map;
/*1).put (K,V)
2).putifabsent
3)putall
4).equal
5).remove(K)
6).remove(K,V)
7).replace(K)
8).replace(K,oldvalue,newValue)
9)containsKey
10)containsValue
11)putAll(Map)
12).size()
13).get(object)*/
public class Assignment87 {
public static void main(String[] args) {
	Map <Integer,String>a=new HashMap <Integer,String>();
	a.put(1, "alisha");a.put(2, "alisha2");
	System.out.println(a);
	a.putIfAbsent(3,"mayra");a.putIfAbsent(4,"mayra2");	System.out.println(a);
a.remove(1);
a.remove(4, "mayra2");
a.replace(2, "mosim");
a.replace(3, "mayra", "Mayuand adu");
System.out.println(a);
boolean b=a.containsKey(1);
System.out.println(b);
boolean b2=a.containsValue("Mayuand adu");
System.out.println(b2);
Map <Integer,String>a3=new HashMap <Integer,String>();
a3.putAll(a);System.out.println(a3);
System.out.println(a3.size());
System.out.println(a3.get(3));
}
}
