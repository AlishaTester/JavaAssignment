package STRING_Program;

public class P {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//count
		//remove duplicates
		String str="prpgramming";
		String name="";
		for(int i=0;i<str.length();i++) {
		if (name.indexOf(str.charAt(i))==-1) {
			
		
		name=name+str.charAt(i);
		}
		}System.out.println(name);

}}
