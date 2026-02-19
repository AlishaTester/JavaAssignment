package assignmentFolder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

//WAP to sort the elements of ArrayList
public class Assignment72 {
public static void main(String[] args) {
	List <String>a=new ArrayList<String>();
	a.add("Family");
	a.add("Alisha");
	a.add("Shaikh");
	a.add("Mayra"); a.add("Adaa"); a.add("Mosim");
	System.out.println("before sorting "+a);
    Collections.sort(a);
	System.out.println("After SoRTING"+a);
}
}
