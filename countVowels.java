package STRING_Program;

public class countVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stint a=
		String name="Programming AAghfEIOU";
		int count=0;
		int consonantcount=0;
		name=name.toLowerCase();
		char c[]=name.toCharArray();
		for (int i=0;i<c.length;i++) {
		
			if (c[i]=='a'||c[i]=='e'||c[i]=='i'||c[i]=='o'||c[i]=='u') {
				count++;
			}else {
				consonantcount++;
			}
		}System.out.println(count);
	}

}
