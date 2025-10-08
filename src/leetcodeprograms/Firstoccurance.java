package leetcodeprograms;

public class Firstoccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a="bnmleetathleetghgfhfgh";
		String b="leet";
		String result ="";
		
		
		int lengthB=b.length();
		
		int i=0;
		int j=0;
		
		while(i<a.length()-lengthB+1) {
			
			j=i;
			while(j<i+lengthB) {
				
				result +=a.charAt(j);
				
				
				j++;
				
			}
			System.out.println(result);
			if(b.equals(result)) {
				
				System.out.println(i);
				break;
			}
			i++;
			
			result="";
		}
		
		
			
			
		
		
		
	}

}
