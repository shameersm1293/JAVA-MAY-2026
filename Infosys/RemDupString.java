package Infosys;

import java.util.LinkedHashMap;
import java.util.Map;

public class RemDupString {
	
	public static void main(String[] args) {
		

		String s = "Automation";

		s = s.toLowerCase();
		char[] s1 = s.toCharArray();
		
			
		Map<Character, Integer> map = new LinkedHashMap<>();
		for(Character s2 : s1) {
		
		int count = 1;
		
		if(!map.containsKey(s2)) {
			map.put(s2, count);
		}
		else {
			map.put(s2, map.get(s2)+1);
		}
			
		}
		for(Map.Entry<Character, Integer> m : map.entrySet()) {
			System.out.println(m.getKey()+"="+m.getValue());
		}
	
	
	}
	
	
	

}
