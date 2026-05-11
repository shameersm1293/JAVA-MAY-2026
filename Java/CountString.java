package Java;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountString {

	public static void main(String[] args) {

		String s = "Java is awesome in selenium, java plays an important role";
		
		s= s.toLowerCase().replaceAll("[^a-z ]", "");

		String[] s1 = s.split(" ");
		
		Map<String, Integer> m = new LinkedHashMap<String, Integer>();

		int count = 1;

		for (int i = 0; i < s1.length; i++) {

			if (!m.containsKey(s1[i])) {

				m.put(s1[i], count);
			}

			else {
				m.put(s1[i], m.get(s1[i]) + 1);

			}
		}
		for (Map.Entry<String, Integer> entry : m.entrySet()) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}

	}

}
