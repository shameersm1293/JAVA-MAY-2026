package Infosys;

import java.util.LinkedList;
import java.util.List;

public class replaceString {

	public static void main(String[] args) {
		
        int[] arr = {1,2,3,4,5,6,7,8};
        
       
//        for(int i=0; i<arr.length; i++) {
        
//        for(Integer x : arr) {
//
//        	List<Integer> numSix = new LinkedList<>();
//        	
//        	List<Integer> otherNum = new LinkedList<>();
//        	
//        	if(x == 6) {
//        		
//        		numSix.add(x);
//        	}
//        	
//        	else {
//        		otherNum.add(x);
//        	}

        List<Integer> result = new LinkedList<>();

        for (int x : arr) {
            if (x == 6) {
                result.add(10);
                result.add(15);
            } else {
                result.add(x);
            }
        }

        System.out.println("Output: " + result);
    }
        	
        	
		
		
		
	}


