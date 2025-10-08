package foreachfunction;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Integer> l=new ArrayList<Integer>();
		l.add(12);
		l.add(14);
		l.add(67);
		
		l.forEach(new Consumer<Integer>() {

			@Override
			public void accept(Integer t) {
				// TODO Auto-generated method stub
				
				System.out.println(t);
				
			}
			
		});
		
		l.forEach((i)->System.out.println(i)
		
				);
	}
	
	Supplier<T>

}
