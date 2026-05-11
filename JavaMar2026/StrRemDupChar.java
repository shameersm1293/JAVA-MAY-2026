package JavaMar2026;

import java.util.LinkedHashSet;
import java.util.Set;

public class StrRemDupChar {
	
	public static void main(String[] args) {
		
		String s = "Automation";

		s = s.toLowerCase();
		
		Set<Character> set = new LinkedHashSet<>();
		
		int count =1;
		char[] s1 = s.toCharArray();
		
		for(int i=0; i<s1.length; i++) {
			
			count ++;
			
			set.add(s1[i]);
		}
		
		System.out.println(set);
		
	}

}
