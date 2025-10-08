package defaultmethods;

import java.util.function.Predicate;

public class PredicatewithTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Predicate<Integer> p =(age)->age>18;
			
		
		
		System.out.println(p.test(12));
	}

}
