package STRING_Program;

public class reverseString {
public static void main(String[] args) {
	String a="auto";//4 5
	String rev="";
	for (int i=a.length()-1;i>=0;i--) {//4,3,2,1,0,
		rev=rev+a.charAt(i);
	}System.out.println(rev);
}
}
