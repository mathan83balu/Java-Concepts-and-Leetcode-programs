package leetcodeprograms;

public class ReverseWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s=" sky is   blue ";
		
		String result="";
		
		String[] s2=s.split("\\W+");
		
		
		for(int i=s2.length-1;i>=0;i--) {
			
	      
	       result +=s2[i];
	       result +=" ";
			
	}
		String result1=result.trim();
		System.out.println(result1);
	}

}
