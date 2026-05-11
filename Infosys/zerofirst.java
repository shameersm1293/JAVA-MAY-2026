package Infosys;

import java.util.LinkedList;
import java.util.List;

public class zerofirst {

	public static void main(String[] args) {
		
		int arr[] = {1,0,0,1,0,1,0};

		List<Integer> zero = new LinkedList<>();
		List<Integer> nonZero = new LinkedList<>();
		
		for(int i=0; i<arr.length; i++) {

//		for(Integer num : arr) {
		
		if(arr[i] == 0) {
			
			zero.add(arr[i]);
			
		}
		else {
			nonZero.add(arr[i]);
		}}
		zero.addAll(nonZero);
		
		System.out.println(zero);
	
		
		
}	
}
