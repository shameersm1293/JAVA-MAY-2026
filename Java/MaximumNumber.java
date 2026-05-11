package Java;

public class MaximumNumber {
	
	public static void main(String[] args) {
		
		int arr[] = {1, 5, 10, 39, 131, 100, 121, 99};
		
	
		int max = 0;
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println(max);
		
		
	}
	
	
	

}
