package InterviewSet04;

import java.util.HashSet;
import java.util.Set;

public class Intersec {
	
	
	public static void main(String[] args) {
		int[] da= {1,2,3,4,5};
		int[] db= {3,4};
		Set<Integer> result= new HashSet<>();
		for(int i=0;i<da.length;i++)
			result.add(da[i]);
		
		for(int i=0;i<db.length;i++) {
			result.add(db[i]);
		}
		System.out.println(result);
	}

}
