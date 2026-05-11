  package Java;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		
        String str1 = "listen", 
        		
        str2 = "silent";
        
        char[] s1 = str1.toCharArray();
        char[] s2 = str2.toCharArray();
        
        Arrays.sort(s1);
        Arrays.sort(s2);
		
        System.out.println(Arrays.equals(s1,s2));
	}
	
}
