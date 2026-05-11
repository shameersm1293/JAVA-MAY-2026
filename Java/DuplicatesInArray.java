package Java;

import java.util.LinkedHashMap;
import java.util.Map;

public class DuplicatesInArray {

	public static void main(String[] args) {
		
        int[] arr = {1, 2, 3, 2, 4, 1};

        for(int i =0; i<arr.length; i++) {
        	
        	for(int j=i+1; j<arr.length; j++) {
        		
        		if(arr[i]==arr[j]) {
        		
            		System.out.println("Repeated Numbers = " + arr[i]);

        		}
}

        }
//		
        
//        int count = 1;
//        
//        Map<Integer, Integer> m = new LinkedHashMap<>();
//        
//        for(Integer x : arr) {
//        	
//        	if(!m.containsKey(x)) {
//        		m.put(x, count);
//        	}
//        	else {
//        		m.put(x, m.get(x)+1);
//        	}
//        	
//        }
//		for(Map.Entry<Integer, Integer> y : m.entrySet()) {
//			System.out.println(y.getKey()+"="+y.getValue());
//		}
	}
	
	
}
