package Java;

public class StringOccurance {

	public static void main(String[] args) {
		
		String s = "Seleniuiiim";
		
		char toFind = 'i';
		
		int occ = 0;
		
		for(int i =0; i<s.length(); i++) {
			
			if(toFind == s.charAt(i)) {
				
				occ ++;
			}
		}
		
		System.out.println(occ);
		
	}
	
}
