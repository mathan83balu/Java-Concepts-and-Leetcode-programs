package leetcodeprograms;

public class Reversevowelsinstringdifferntway {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s="icecream";
		
	    char[] c=s.toCharArray();
	
		String vowels="aeiouAEIOU";
		
		int left=0;
		int right=c.length-1;
		
		while(left<right) {
			
			while(left<right && vowels.indexOf(c[left])==-1) {
				
				left++;
			}
			
			while(left<right && vowels.indexOf(c[right])==-1){
				
				right--;
				
			}
			
			char temp=c[left];
			c[left]=c[right];
			c[right]=temp;
			
			left++;
			right--;
		}
		
		
		
		System.out.println(String.valueOf(c));
	}

}
