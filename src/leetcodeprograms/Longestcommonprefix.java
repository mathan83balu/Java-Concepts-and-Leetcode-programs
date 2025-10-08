package leetcodeprograms;

public class Longestcommonprefix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String[] s = {"dog","racecar","car"};
		
		String s1="";
		String s2="";
		String s3="";
		String Commonprefix="";
		
		for(int i=0;i<s.length;i++) {
			
			 s1=s[0];
			 s2=s[1];
			 s3=s[2];
			
		}
		
			
			if(s1.charAt(0)==s2.charAt(0) && s2.charAt(0)==s3.charAt(0)) {
				
				System.out.println("common prefix is there..");
				
				int l1=s1.length();
				int l2=s2.length();
				int l3=s3.length();
				int minimumLenth=0;
				
				if(l1>l2 ) 
					
					minimumLenth=l2;
			    else
					minimumLenth=l1;
				if(l2>l3)
					minimumLenth=l3;
				else
					minimumLenth=l2;
				
				
				
			System.out.println(minimumLenth);
			
			for(int m=0;m<minimumLenth;m++) {
				
				if(s1.charAt(m)==s2.charAt(m) && s2.charAt(m)==s3.charAt(m)) {
					
					 Commonprefix +=s1.charAt(m);
				}
			}		
			
			
		}
			else {
				
				System.out.println("");
			}
			
			System.out.println(Commonprefix);
	}

}
