package STRING_Program;

public class Removeduplicatecharacter {


		public static void main(String[] args) {
			

	        String str = "programming";
	        String result = "";

	        System.out.print("Duplicate characters: ");

	        for (int i = 0; i < str.length(); i++) {

	            // if character already exists in result, it's a duplicate
	            if (result.indexOf(str.charAt(i)) != -1) {
	                System.out.print(str.charAt(i) + " ");
	            } else {
	                result = result + str.charAt(i);
	            }
	        }
	    }
	}
