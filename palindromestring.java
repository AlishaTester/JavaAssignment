package STRING_Program;

public class palindromestring {
	public static void main(String[] args) {
		String a="mom";//4 5
		String rev="";
		for (int i=a.length()-1;i>=0;i--) {//4,3,2,1,0,
			rev=rev+a.charAt(i);
		}System.out.println(rev);
		if (a.equals(rev)) {
			System.out.println("string is palindrome");
		}else {
			System.out.println("string is  not palindrome");
		}
		
		
	}
}
