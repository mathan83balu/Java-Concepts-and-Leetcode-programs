package leetcodeprograms;

public class IsSubsequence {

	public static void main(String[] args) {
	

		String s="aaaaaa";
		String t="bbaaaa";
		
		String result="";
		int i=0;
		int j=0;
		
		while(i<s.length()) {
			
			while(j<t.length() && s.charAt(i)!=t.charAt(j) ) {
				
				if(s.charAt(i)==t.charAt(j)){
					
					//System.out.println(s.charAt(i));
					result +=t.charAt(j);
					break;
					
				}
				j++;
			}
			i++;
			j++;
		}
		
		System.out.println(result);
		if(s.equalsIgnoreCase(result)) {
			
			System.out.println("is subsequence");
		}
	}

}
