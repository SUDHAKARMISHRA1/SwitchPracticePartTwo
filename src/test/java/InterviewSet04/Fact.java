package InterviewSet04;

public class Fact {

	public static int getFact(int num) {
		if(num==0) {
			return 1;
		}
		
		return num * getFact(num-1);
		
	}
	
	public static void main(String[] args) {
		int num =5;
		int fact= getFact(num);
		System.out.println(fact);
	}
}
