package JavaMar2026;

public class SecondLargestNumber {
	
	public static void main(String[] args) {
		
		int arr[] = {12, 77, 98, 97, 88, 86};
		
		int first = 0;
		
		int second = 0;
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i]>first) {
				first = arr[i];
			}
			else if(arr[i]>second) {
				second = arr[i];
			}
			
		}
	System.out.println(second);	
		
	}

}
