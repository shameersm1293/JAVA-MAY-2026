package JavaMar2026;

import java.util.LinkedHashMap;
import java.util.Map;

public class a2b2c2d2 {

	public static void main(String[] args) {
		
		String s = "aabbccdd";

		char[] s1 = s.toCharArray();
	
		Map<Character, Integer> map = new LinkedHashMap<>();
		
		int count =1;
		
		for(Character s2 : s1) {
			
			if(!map.containsKey(s2)) {
				map.put(s2, count);
			}
			else {
				map.put(s2, map.get(s2)+1);
			}
			
		}
		for(Map.Entry<Character, Integer> x : map.entrySet()) {
			System.out.print(x.getKey()+""+x.getValue());
		}
		
	
	
	
	}
	
	
	
	}