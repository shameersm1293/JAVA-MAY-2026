package FirstRun;

import java.util.LinkedList;
import java.util.List;

public class OnlyNumeris {
	
	public static void main(String[] args) {
		
		String[] s = {"123","false","1true123","6458"};
	
		List<Integer> list = new LinkedList<>();
		
		for(String x : s) {
			if(x.matches("\\d+")) {
				list.add(Integer.parseInt(x));
			}
		}
		System.out.println(list);
				
		
	}

}

//String[] s = {"123","false","1true123","6458"};
//
//List<String> list = new LinkedList<>();
//
//for(String x : s) {
//	if(x.matches("[^a-zA-z]+")) {
//		list.add(x);
//	}
//}
//System.out.println(list);
//		


