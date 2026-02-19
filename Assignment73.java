package assignmentFolder;

import java.util.ArrayList;

public class Assignment73 {
public static void main(String[] args) {
	//WAP using below methods of ArrayList.1).clone()
	//2).equals()3)LastIndexof()
	
	ArrayList<String>s=new ArrayList<String>();
	s.add("ALISHA"); s.add("SHAIKH");s.add("ALISHA");s.add("ADAA");s.add("MAYRA");
	ArrayList<String>s1= (ArrayList<String>)s.clone();
	System.out.println(s1);
	boolean b=s.equals(s1);
    System.out.println(b);
    //last indexof
System.out.println(s.lastIndexOf("ALISHA"));    
	
}
}
