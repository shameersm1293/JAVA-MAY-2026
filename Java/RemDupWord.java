package Java;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemDupWord {

	public static void main(String[] args) {
		
	
	String s= "This is a test and this is only a test";
	
	s = s.toLowerCase();
	
	String[] s1 = s.split(" ");
		
	HashSet<String> set = new LinkedHashSet<>();
	
//	for(int i=0; i<s1.length; i++) {
	for(String x : s1) {	
	
		set.add(x);
	}
	
	System.out.print(set);


	}

}
