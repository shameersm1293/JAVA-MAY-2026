package FirstRun;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class StringNumber {

	public static void main(String[] args) {
		
		String s = "C1AB32";
		
		
//		List<Character>ch = new LinkedList<>();
//		
//		List<Integer> num = new LinkedList<>();
//		
		String String = s.replaceAll("[^a-zA-Z ]", "");
		char[] s3 = String.toCharArray();
		
		Arrays.sort(s3);

		String Numbers = s.replaceAll("[a-zA-Z ]", "");
		char[] s4 = Numbers.toCharArray();
		Arrays.sort(s4);
		
		
		StringBuffer str = new StringBuffer();
		str.append(s3);
		str.append(s4);
		System.out.println(str.toString());
		
	}
	
}
