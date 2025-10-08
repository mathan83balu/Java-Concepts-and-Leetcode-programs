package leetcodeprograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class LetterCombinations {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Map<Character,String> m=new HashMap<Character,String>();
		m.put('1', "");
		m.put('2', "abc");
		m.put('3', "def");
		m.put('4', "ghi");
		m.put('5', "jkl");
		m.put('6', "mno");
		m.put('7', "pqrs");
		m.put('8', "tuv");
		m.put('9', "wxyz");
		
		String s="2345";
		
		
	
		List<String> result=new ArrayList<String>();
		result.add("");
		
		
			
			
				
				for(int i=0;i<s.length();i++) {
					
					
					
				
					String letter=m.get(s.charAt(i));
					
					System.out.println(letter);
					
					List<String> comb=new ArrayList<String>();
					
					
					for(String r:result) {
						
						
						for(int j=0;j<letter.length();j++) {
							
							
							comb.add(r+letter.charAt(j));
							
							System.out.println(letter.charAt(j));
						}
						
					}
					
					result=comb;

					
				}
				
				
					
				
				
				
					 
					
					 
					 
					
				

			
			
		
				
				System.out.println(result);

	}
	

}
