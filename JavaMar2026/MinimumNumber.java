package JavaMar2026;

public class MinimumNumber {
	
	public static void main(String[] args) {
		
		int arr[] = {12, 77, 98, 97, 88, 86, 4};

		int min = arr[0];
		
		for(int i=0; i<arr.length; i++) {
			
			if(min>arr[i]) {
				
				min = arr[i];
				
			}
		}
		System.out.println(min);
		
	}

}
