package Infosys;

import java.util.LinkedList;
import java.util.List;

public class OnlyNumeric {
	
	public static void main(String[] args) {
		
		
		String[] s = {"123","false","1true123","6458"};
				
		List<String> li = new LinkedList<>();
		
		for(String s1 : s) {
			
			if(s1.matches("[^a-zA-Z]+")) {
				
				li.add(s1);
				
			}
				
		}
System.out.println(li);	
	}
}
