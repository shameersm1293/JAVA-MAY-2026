package Java;

public class SecondLargestNumber {

	public static void main(String[] args) {
		
		int arr[] = {5, 10, 39, 131, 4, 100, 121, 99};

		int first = 0;
		
		int second = 0;
		
		for(int i =0; i<arr.length; i++) {
			
			if(arr[i]>first) {
				
				first = arr[i];
			}
			
			else if (arr[i]>second) {
					second=arr[i];
				
			}
		}
		System.out.println(second);
		
		
	}
}
