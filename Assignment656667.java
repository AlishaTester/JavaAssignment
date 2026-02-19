package assignmentFolder;

import java.util.ArrayList;

public class Assignment656667 {
	public static void main(String[] args) {
		 ArrayList<String> a1=new ArrayList<String>();
	        a1.add("Vaibhav");
	        a1.add("Anita");
	        a1.add("Firoz");
	        a1.add("Suman");
	        a1.add("Kalyani");
	        System.out.println(a1);
            boolean b=a1.isEmpty();
            System.out.println(b);
            //adding null values
            System.out.println(a1.add(null));
            System.out.println(a1);
            //WAP to erase all the elements of the arraylist.
            a1.clear();
            System.out.println(a1);
	                
	               
	}

}
