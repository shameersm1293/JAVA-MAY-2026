package Infosys;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class reorderString {
	
	
	
	public static void main(String[] args) {
		
		
		String s = "C1AB32";
				
		String c = s.replaceAll("[^a-zA-Z ]", "");
		
		String i = s.replaceAll("[a-zA-Z ]", "");
		
		char[] cha = c.toCharArray();
		char[] num = i.toCharArray();
		
		Arrays.sort(cha);
		Arrays.sort(num);
		
		String res = new String(cha)+ new String(num);
		
		System.out.println(res);
	}

}
