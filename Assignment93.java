package assignmentFolder;

import java.util.Stack;
import java.util.Vector;

public class Assignment93 {
public static void main(String[] args) {
	 System.out.println("==== Vector Capacity Doubling ====");
     Vector<Integer> v = new Vector<>();
    System.out.println("default capacity of Vector"+v.capacity()); 
    for(int i=0;i<=10;i++) {
    	v.add(i);
    	System.out.println("value added in "+i+"current capacity of vector"+v.capacity());
    }System.out.println("==== Stack Capacity Doubling ====");
   Stack<Integer> v2 = new Stack<>();
   System.out.println("default capacity of stack"+v2.capacity()); 
   for(int i=0;i<=10;i++) {
   	v2.add(i);
   	System.out.println("value added in "+i+"current capacity of vector"+v2.capacity());
}
}
}