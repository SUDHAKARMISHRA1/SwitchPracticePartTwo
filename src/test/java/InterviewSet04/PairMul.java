package InterviewSet04;

public class PairMul {
	
	
	public static void main(String[] args) {
		int[] data = {1,2,3,4,6};
		int total = 6;
		
		for(int i=0;i<data.length;i++) {
			for(int j=i+1;j<data.length;j++) {
				if(data[i]*data[j]==total) {
					System.out.println("The pair is " +data[i] + " and " +data[j]);
				}
			}
		}
		
	}

}
