package assignmentFolder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* WAP on Collections using below methods.

a)singleton()
b)singletonMap()
c)singletonList()*/
public class Assignment95 {
public static void main(String[] args) {
	List<String>a=Collections.singletonList("dgf");
	System.out.println(a);
a.add("dhfvh");
	Map<Integer,String>b=Collections.singletonMap(2, "alisha");
	b.put(9, "hjk");	
	Set <String>k=	Collections.singleton("hjk");
	k.add("hjk");
}
}
