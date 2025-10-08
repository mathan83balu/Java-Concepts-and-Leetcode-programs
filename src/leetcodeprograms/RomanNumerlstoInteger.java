package leetcodeprograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class RomanNumerlstoInteger {
	
	static Map<Character,Integer> m=new HashMap<Character,Integer>();
	
	
	 static int number=0;
	 
    public static void romanToInt(String s) {
    	
    	
    	
    	for(int i=0;i<s.length();i++) {
    		
    		for(Entry<Character, Integer> e :m.entrySet()) {
    			
    			if(s.charAt(i)==e.getKey()) {
    				
    				number +=e.getValue();
    				
    				char current=s.charAt(i);
    				
    				char prevoius = 0;
    				
    				int k=i-1;
    				
    			    if(k>=0) {
    					
    				   prevoius=s.charAt(i-1);
    			    
    				   if(current=='X' && prevoius=='I' || current=='V' && prevoius=='I') {
    					
    					number =number-m.get('I');
    					number =number-m.get('I');
    					
    					
    				    }
    				
                        if(current=='L' && prevoius=='X' || current=='C' && prevoius=='X') {
    					
    					number =number-m.get('X');
    					number =number-m.get('X');
    				    }
                     
                        if(current=='D' && prevoius=='C' || current=='M' && prevoius=='C') {
     					
     					number =number-m.get('C');
     					number =number-m.get('C');
     				    }
                        
                        
    			    }		
                     
    			    
    			    
    			     
    				
    			}
    					
    			
    			}
    		
    		
    	}

    	
    	System.out.println(number);
		

}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		m.put('I', 1);
		m.put('V', 5);
		m.put('X', 10);
		m.put('L', 50);
		m.put('C', 100);
		m.put('D', 500);
		m.put('M', 1000);
		
		romanToInt("III");
		
		
	}

}
