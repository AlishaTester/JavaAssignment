package assignmentFolder;

import java.util.ArrayList;

public class Assignment6869 {
public static void main(String[] args) {
	 ArrayList<String> a1=new ArrayList<String>();
     a1.add("Vaibhav");
     a1.add("Anita");
     a1.add("Firoz");
     a1.add("Suman");
     a1.add("Kalyani");
     System.out.println(a1);
     System.out.println(a1.contains("FRHAAN"));
     ArrayList<String> a2=new ArrayList<String>();
     a2.addAll(a1);
     System.out.println(a2);
     a2.remove("Vaibhav");
     System.out.println(a2);
     a2.remove(0);
     System.out.println(a2);
     a1.addAll(a2);
     System.out.println(a1);
     a1.removeAll(a2);
     System.out.println(a1);
     //WAP of Arrayl;ist using below methods.

    // a)remove(object)
    // b)remove(index,element)
     //c)removeAll(Collection)
}
}
