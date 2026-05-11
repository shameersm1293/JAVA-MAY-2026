package Java;

public class MinimumNumber {
	
	public static void main(String[] args) {
		
		
		int arr[] = {5, 10, 39, 131, 4, 100, 121, 99};
		
		int min = arr[0];
		
		for(int i =0; i<arr.length; i++) {
			
			if(min>arr[i]) {
				
				min=arr[i];
			}
		}
		
		System.out.println(min);
		
		
		
	}

}
