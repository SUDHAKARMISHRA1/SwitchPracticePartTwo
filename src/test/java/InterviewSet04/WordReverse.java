package InterviewSet04;

public class WordReverse {

	
	public static void main(String[] args) {
		String data = "My name is khan";
		String rev = "";
		String[] sData= data.split(" ");
		
		for(int i=sData.length-1;i>=0;i--) {
			rev =rev+sData[i]+" ";
		
		}
	System.out.println(rev);
	}
}
