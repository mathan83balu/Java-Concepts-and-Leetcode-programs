package leetcodeprograms;

import java.util.Arrays;

public class ReversevowelsinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="IceCreAm";
		
		//String s1=s.toLowerCase();
		
		char[] c=s.toCharArray();
		
		
		int i=0;
		
		char temp=0;
		
		for(int j=c.length-1;i<j;j--) {
			
			
			
			if(c[j]=='a'||c[j]=='e'||c[j]=='i'||c[j]=='o'||c[j]=='u'||c[j]=='A'||c[j]=='E'||c[j]=='I'||c[j]=='O'||c[j]=='U') {
				
				
					
					
                   while(i<j) {
					
					if(c[i]=='a'||c[i]=='e'||c[i]=='i'||c[i]=='o'||c[i]=='u'||c[i]=='A'||c[i]=='E'||c[i]=='I'||c[i]=='O'||c[i]=='U') {
						
						
						temp=c[j];
						c[j]=c[i];	
						c[i]=temp;
						
						
						i++;
						break;
						
						
						
					}
					i++;
				}
				
			}
			
			
		}
		
		

		String result=new String(c);
		
		System.out.println(result);
			
			
		
	}
		
	}


