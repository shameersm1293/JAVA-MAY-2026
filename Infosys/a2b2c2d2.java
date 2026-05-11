package Infosys;

import java.util.LinkedHashSet;
import java.util.Set;

public class a2b2c2d2 {

	public static void main(String[] args) {
		
		String[] s = {"123", "false", "1true3", "6458" };
 			
		Set<String> set = new LinkedHashSet<>();
			
		for(String s1 : s) {

			if(s1.matches("[^a-zA-Z]+")) {
			
			set.add((s1));
			}}
			System.out.println(set);
		
	}}