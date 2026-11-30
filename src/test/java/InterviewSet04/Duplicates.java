package InterviewSet04;

import java.util.HashSet;
import java.util.Set;

public class Duplicates {
	
	public static void main(String[] args) {
		int[] data = {1,2,3,2,4,6};
		Set<Integer> result = new HashSet<>();
		
		for(int i=0;i<data.length;i++) {
			if(result.add(data[i])==false) {
				System.out.println(+data[i] +" is duplicates");
			}
		
		}
		
	}

}
