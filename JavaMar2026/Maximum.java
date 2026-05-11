package JavaMar2026;

public class Maximum {
	
	public static void main(String[] args) {
		
		int arr[] = {12, 77, 98, 97, 88, 86};

		int max = 0;
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i]>max) {
				
				max = arr[i];
			}
			
		}
		System.out.println(max);
		
	}

}
