package April_2026;

import java.util.LinkedHashMap;
import java.util.Map;

public class DupInArray {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,4,2,9,1,6,7,8,3,9};
		
		Map<Integer, Integer> map = new LinkedHashMap<>();
		int count = 1
				;
		for(Integer num : arr) {
			if(!map.containsKey(num)) {
				map.put(num, count);
			}
			else {
			map.put(num, map.get(num)+1);
		}
	
	
}
		for(Map.Entry<Integer, Integer> m : map.entrySet()) {
			if(m.getValue()>1) {
			System.out.println(m.getKey()+"="+m.getValue());
		}
}}
}