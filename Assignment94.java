package assignmentFolder;

import java.util.ArrayList;
import java.util.Collections;

/* WAP on Collections using below methods.
a)min()
b)max()
c)frequency()
d)sort()
e)reverse()
f)shuffle()
g)binarySearch()
h)rotate()
i)disjoint()
j)copy()
k)replaceAll()
l)fill()*/
public class Assignment94 {
public static void main(String[] args) {
	ArrayList<Integer>s=new ArrayList<Integer>();
	s.add(10);s.add(144);s.add(1);s.add(98);s.add(1);s.add(1);
	System.out.println("given array list"+s);
	System.out.println(Collections.max(s));
	System.out.println(Collections.min(s));
	int Count =Collections.frequency(s, 1);
	System.out.println(Count);
	Collections.sort(s);
	System.out.println("after array list sorting"+s);
int b=Collections.binarySearch(s, 144);
System.out.println("searching element by binary"+b);
Collections.reverse(s);
	System.out.println("after array list after reversing "+s);
	Collections.shuffle(s);
	System.out.println("list after shuffling"+s);
	Collections.rotate(s, 2);
	System.out.println("list after rotating list by 2"+s);
	Collections.rotate(s, -2);
	System.out.println("list after rotating list by 2"+s);
	ArrayList<Integer>s2=new ArrayList<Integer>();
	s2.add(0);s2.add(3);s2.add(8);s2.add(98);s2.add(1);s2.add(1);
	System.out.println(s2);
	Collections.copy(s2, s);
	System.out.println("Collections after copying s in s2"+s2);
	System.out.println(Collections.disjoint(s, s2));
	Collections.replaceAll(s2, 1, 0);System.out.println(s2);
	Collections.fill(s2, 9);System.out.println(s2);
}
}