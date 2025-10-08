package leetcodeprograms;

import java.util.ArrayList;
import java.util.List;

public class ParenthesesCombinations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		char o='(';
		char c=')';
		
		int input=2;
		
		List<Character> l=new ArrayList<Character>();
		
		List<String> result=new ArrayList<String>();
		result.add("");
		
		
		
		for(int i=0;i<input;i++) {
			
			l.add(o);
			l.add(c);
			
			
			List<String> temp=new ArrayList<String>();
		
		
		  for(String r:result) {
			
			for(Character s:l) {
			
			
			   temp.add(r+s);
			
				
				
			
			
			}
			
			result=temp;
			
		}
		
		
		}
		System.out.println(result);

	}
}
