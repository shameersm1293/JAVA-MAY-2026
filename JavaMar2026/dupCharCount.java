package JavaMar2026;

import java.util.LinkedHashMap;
import java.util.Map;

public class dupCharCount {
	
	public static void main(String[] args) {
		
		String s = "Automation";

		s= s.toLowerCase();
		
		char[] s1 = s.toCharArray();
		
		Map<Character, Integer> map = new LinkedHashMap<>();
		
		int count =1;
		
		for(int i=0; i<s1.length; i ++) {
			
			if(!map.containsKey(s1[i])) {
				map.put(s1[i], 1);
			}
			else {
				map.put(s1[i], map.get(s1[i])+1);
			}
			
		}
		for(Map.Entry<Character, Integer> mp : map.entrySet()) {
			System.out.println(mp.getKey()+"="+mp.getValue());
			
		}
		
	}

}
