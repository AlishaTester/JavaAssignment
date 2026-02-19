package STRING_Program;

import java.util.HashMap;
import java.util.Map;

public class CountofEachCharcter {

	 public static void main(String[] args) {

	        String str = "programming";
	        str = str.toLowerCase();   // handle uppercase

	        Map<Character, Integer> map = new HashMap<>();

	        for (char ch : str.toCharArray()) {

	            if (ch != ' ') {   // ignore spaces
	                map.put(ch, map.getOrDefault(ch, 0) + 1);//logic
	               map.put(ch, map.getOrDefault(ch, 0)+1);
	            }
	        }

	        System.out.println(map);
	    }
	
}
