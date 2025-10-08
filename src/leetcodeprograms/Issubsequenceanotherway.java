package leetcodeprograms;

public class Issubsequenceanotherway {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="aaaa";
		String t="bbaaaa";
		
		String result="";
		int i=0;
		int j=0;
		
		
		while(i<s.length() && j<t.length()) {
			
			
			if(s.charAt(i)==t.charAt(j)) {
				
				i++;
			}
			j++;
		}
		
		if(i==s.length()) {
			
			System.out.println("is subsequence");
		}
	}

}
