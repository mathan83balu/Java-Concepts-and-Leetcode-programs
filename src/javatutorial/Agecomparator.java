package javatutorial;

import java.util.Comparator;

public class Agecomparator implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		// TODO Auto-generated method stub
		
		Student s1=(Student) o1;
		Student s2=(Student) o2;
		
		if (s1.Age==s2.Age) 
		     return 0;
		
		else if(s1.Age>s2.Age) 
			return 1;
		
		
		else 
			return -1;
		
		
	
	
		}

}
