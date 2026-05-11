 package Java;

import java.util.LinkedHashMap;
import java.util.Map;

public class RemDupChar {
	
	public static void main(String[] args) {
		
		String s = "aabbccdd";
		Map<Character, Integer> m = new LinkedHashMap<Character, Integer>();

		char[] s1 = s.toCharArray();
		
		int count =1;
		for(int i =0; i<s1.length; i++) {
			
			if(!m.containsKey(s1[i])) {
				m.put(s1[i], count);
				
			}
			else{
				m.put(s1[i], m.get(s1[i])+1);
			}
			}
		
//	for(char y : m.keySet()) {
//		System.out.println("result"+"="+y);
		for (Map.Entry<Character, Integer> entry : m.entrySet()) { 
			System.out.print(entry.getKey() + "" + entry.getValue());
	}
		
		
		
		
	}

}
