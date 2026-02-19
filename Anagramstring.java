package STRING_Program;

import java.util.Arrays;

public class Anagramstring {
public static void main(String[] args) {
	String s="saw";
	String s2="waes";
	//first sort it
char a[]=s.toCharArray();
char a2[]=s2.toCharArray();
Arrays.sort(a2);Arrays.sort(a);
System.out.println(Arrays.toString(a2));
System.out.println(Arrays.toString(a));
if (Arrays.equals(a, a2)) {
	System.out.println("string is anagram");
}else {
	System.out.println("string is not anagram");
}
}
}
