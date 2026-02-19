package assignmentFolder;

public class assignment98 {
	public static void main(String[] args) {
		//WAP for UnChecked Exceptions which is mentioned
		//arithmatic
		int a=10;
		int b=0;
		int c=a/b;
		// string null pointer exception
		String a2=null;
		System.out.println(a2.length());
		//Arrayindex out of bound
		int a3[]=new int[1];
		a3[0]=9;
		a3[1]=23;
		//String index out of bound
		String g="ali";
		System.out.println(g.charAt(9));
		
	}

}
