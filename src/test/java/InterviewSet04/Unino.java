package InterviewSet04;

import java.util.HashSet;
import java.util.Set;

public class Unino {
	
	public static void main(String[] args) {
		int[] da= {1,2,3,4,5};
		int[] db= {3,4};
		Set<Integer> result= new HashSet<>();
		for(int i=0;i<da.length;i++) {
			for(int j=0;j<db.length;j++) {
				if(da[i]==db[j]) {
					result.add(da[i]);
				}
			}
		}
		
		
		System.out.println(result);
	}

}
