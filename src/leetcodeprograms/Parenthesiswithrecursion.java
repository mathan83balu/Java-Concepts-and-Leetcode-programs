package leetcodeprograms;

import java.util.ArrayList;
import java.util.List;

public class Parenthesiswithrecursion {
	
	
	public static void backtrack(int count,List<String> cu,int index) {
		
		
		List<String> result=new ArrayList<String>();
		result.addAll(cu);
		
		char o='(';
		char c=')';
		
		for(int i=0;i<count;i++) {
			
			
			cu.add(""+o+c);
			backtrack(2, cu, i+1);
			cu.remove(count-1);
			
					
		}
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> current=new ArrayList<String>();
		backtrack(2,current,0 );
		
	}

}
