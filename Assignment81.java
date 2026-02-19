package assignmentFolder;

import java.util.Vector;

public class Assignment81 {
public static void main(String[] args) {
	Vector <String>s=new Vector<String>();
	s.add("sone");
	s.add("monu");
	s.add(2, null);
	System.out.println(s);
	s.addElement("chill");
	Vector <String>s2=new Vector<String>();
	s2.add("so2");
	s2.add("m3u");
	s2.add(2, "ghj");
	System.out.println(s2);
	s2.addAll(s);
	System.out.println(s2);
	boolean b=s2.containsAll(s);
System.out.println(s2.contains("alisha"));
System.out.println(s2.elementAt(2));
System.out.println(s2.get(0));
s2.insertElementAt("alisha", 0);
System.out.println(s2);
System.out.println(s2.equals(s));
}
}
