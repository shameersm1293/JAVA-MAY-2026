package FirstRun;

import java.util.LinkedHashMap;
import java.util.Map;

public class aabbccdd {

	public static void main(String[] args) {
		
		String s = "aabbccdd";
		
		String s1 = s.replaceAll("[^A-Za-z ]"," ");
		
		char[] s2 = s1.toCharArray();

	Map<Character, Integer> m = new LinkedHashMap<>();
	
	int count = 1;
	
	for(Character s3 : s2) {
		
		if(!m.containsKey(s3)) {
			
			m.put(s3, count);
			
			
		}
		else {
			m.put(s3, m.get(s3)+1);
		}
	}
	for(Map.Entry<Character, Integer> m1: m.entrySet()) {
		System.out.print(m1.getKey()+""+m1.getValue());
	}
	
	
}
}