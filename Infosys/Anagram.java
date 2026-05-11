package Infosys;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {

		String str1 = "listen";
		 String str2 = "Silent";
		 
		 str1 = str1.toLowerCase();
		 str2 = str2.toLowerCase();

		char[] s1 = str1.toCharArray();
		char[] s2 = str2.toCharArray();
		
		Arrays.sort(s1);
		Arrays.sort(s2);

		System.out.println(Arrays.equals(s1,s2));
		
		
	}

}
