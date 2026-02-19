package STRING_Program;

public class ContSpecificcharacter {
	public static void main(String[] args) {
		

        String str = "programming";
String count1=str.replace("m", "");
count1.length();
str.length();
	int totalc=str.length()-count1.length();
	System.out.println(totalc);
}
}