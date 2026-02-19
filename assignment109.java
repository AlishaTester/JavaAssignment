package assignmentFolder;

import java.util.ArrayList;
import java.util.List;

public class assignment109 {
public static void main(String[] args) {
	//classtype casting-upcasting
	List <String >a=new ArrayList<String>();//implicvite way
	a.add(null);a.add("ali");
	a.add("asdg");
	a.add("ali");
	a.get(0);
	a.lastIndexOf("ali");
	//explicite way
	List <String >a2=(List<String>)new ArrayList<String>();
}
}
