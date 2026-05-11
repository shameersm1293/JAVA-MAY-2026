package FirstRun;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class ZeroFirstOneSecond {
	
	public static void main(String[] args) {
		
		int arr[] = {1,0,0,1,0,1,0};
		
//		List<Integer> zero = new LinkedList<>();
//		
//		List<Integer> Numbers = new LinkedList<>();
//		
//		
//		for(Integer num : arr) {
//			
//			if(num == 0) {
//				
//				zero.add(num);
//			}
//			else {
//			Numbers.add(num);
//			}
//		}
//		zero.addAll(Numbers);
//		System.out.println(zero);
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		
		
		
	}

}
