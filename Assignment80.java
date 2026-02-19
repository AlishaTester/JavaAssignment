package assignmentFolder;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;
public class Assignment80 {
public static void main(String[] args) {
//WAP to store elements in a vector and to iterate the elements using
//1)Enumeration2)ListIterator3)Iterator	
	Vector <String>a=new Vector<String>();
	a.add("MOSIM"); a.add("ALISHA"); a.add("MAYRA"); a.add("ADAA");
	a.add(0, null); a.addElement("***");
Enumeration<String>b=a.elements();
System.out.println("forward iteration by eneumaration");
while(b.hasMoreElements()) {
	System.out.println(b.nextElement());
}
ListIterator<String>k=a.listIterator();
System.out.println("forward iteration by listIterator");
while(k.hasNext()) {
	System.out.println(k.next());
	
}System.out.println("********");
System.out.println("Backward iteration by listIterator");
while(k.hasPrevious()) {
	System.out.println(k.previous());
}System.out.println("iteratr using iterator");
Iterator<String>g=a.iterator();
while(g.hasNext()) {
	System.out.println(g.next());
}

}
}
