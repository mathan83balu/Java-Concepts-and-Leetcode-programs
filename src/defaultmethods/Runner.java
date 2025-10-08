package defaultmethods;

import java.util.function.Function;
import java.util.function.Predicate;

public class Runner{

     
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		
		Function<String, String> tenth=(str) ->{
		System.out.println("tenth");
		
		return "sdds ";
	};
	
	Function<String, String> elevneth=(str) ->{
		System.out.println("eleventh");
		
		return "e ";
	};
	
	tenth.andThen(elevneth).apply("study");
	tenth.compose(elevneth).apply("study");

	Predicate<T>
}
}
