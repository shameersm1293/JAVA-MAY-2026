package Java;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemDupString {
	
	public static void main(String[] args) {
	
			
			String s = "Automation";
			
			s = s.toLowerCase();
			
			
			HashSet<Character> set = new LinkedHashSet<>();
			char[] c = s.toCharArray();
			
//			for(int i=0; i<c.length; i++) {
				
for(char x : c) {				
				set.add(x);
			
			}			
			
			for(char ch: set) {
				System.out.print(ch);

			}		
			
	}
		
		
	

}
