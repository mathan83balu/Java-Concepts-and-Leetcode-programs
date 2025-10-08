package leetcodeprograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class ValidParentheses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Map<Character,Character> m=new HashMap<Character, Character>();
		
		m.put(')', '(');
		m.put('}', '{');
		m.put(']', '[');
		
		Stack<Character> st=new Stack<Character>();
		
		
		String s="({}[]";
		
		char[] c=s.toCharArray();
		
		for(char c1:c) {
			
			if (c1=='('|| c1=='{'|| c1=='[') {
				
				st.push(c1);
				
			}
			
			if((c1==')'|| c1=='}'|| c1==']')) {
				
				if(st.peek()==m.get(c1)) {
					st.pop();
				}
				
				else
					System.out.println("false");
			}
			
			
		}
		
		if(!st.isEmpty())
			System.out.println(false);
	}
}
