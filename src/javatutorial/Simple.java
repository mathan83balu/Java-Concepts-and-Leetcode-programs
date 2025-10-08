package javatutorial;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Simple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List l=new ArrayList();
		l.add(new Student(109,"mathan",30));
		l.add(new Student(110,"priya",29));
		
		System.out.println(l);
		Collections.sort(l, new Agecomparator());
		
		System.out.println(l);
		
		Iterator itr=l.iterator();  
		while(itr.hasNext()){  
		Student st=(Student) itr.next();  
		System.out.println(st.Employeeid+" "+st.name+" "+st.Age);  
		}  
		
	}

}
