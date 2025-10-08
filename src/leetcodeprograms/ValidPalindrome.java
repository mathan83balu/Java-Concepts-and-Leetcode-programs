package leetcodeprograms;

public class ValidPalindrome {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s=".";
		String s1 ="";
		
		
	    char[] c=s.toCharArray();
	    
	    for(char c1:c) {
	    	
	    	
	    	if (Character.isLetterOrDigit(c1)) {
	    		
	    		 s1 +=""+c1;
	    	}
	    	
	    }
	    
	    System.out.println(s1);
	    
	    String lowercase=s1.toLowerCase();
	    
	    char[] c2=lowercase.toCharArray();
	    int i=0;
	    int j=c2.length-1;
	    
	    if(s.isBlank()) {
	    	
	    	System.out.println("this is palindrome");
	    }
	    while(i<j ){
	    	
	    	if(c2[i]!=c2[j]) {
	    		
	    		System.out.println("this is not palindrome");
	    		break;
	    	}
	    	i++;
	    	j--;
	    }
	    
	}

}
