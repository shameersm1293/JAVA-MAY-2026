package FirstRun;

import java.util.LinkedHashMap;
import java.util.Map;

public class RemDupString {
	
	public static void main(String[] args) {
		
		String s = "Automation";
		
		s = s.toLowerCase();
		
		
		Map<Character, Integer> map = new LinkedHashMap<>();

		int count = 1;
		
		for(Character s1 : s.toCharArray()) {
			
			if(!map.containsKey(s1)) {
				map.put(s1, count);
			}
			else {
				map.put(s1, map.get(s1)+1);
			}
			
		}
		for(Map.Entry<Character, Integer> mp : map.entrySet()) {
			System.out.print(mp.getKey()+"="+mp.getValue()+",");
		}
		
		
//		Set<Character> set = new LinkedHashSet<>();
//		
////		int count = 1;
//		
//		for(Character s1 : s.toCharArray()) {
//			
//			set.add(s1);
//		}
//		System.out.println(set);
	
	
	
	}
}
