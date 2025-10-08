package streamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> l=new ArrayList<String>();
		
		l.add("mathan");
		l.add("priya");
		l.add("managal");
		
		List<Integer> li= Arrays.asList(2,5,1,5);
		Optional<Integer> op= li.stream().reduce(0,(sum,add)->sum+add);
		System.out.println(op.get());
		Collections.sort(null, Comparator.comparing(null));
		
		l.stream().sorted().forEach(System.out::println);
		System.out.println(l.stream().map(g->g.length()).collect(Collectors.tom));
		
		//l.stream().skip(2).forEach(System.out::println);
		//l.stream().limit(2).forEach(System.out::println);
		//System.out.println(l.stream().filter(g->g<40).collect(Collectors.toList()));
	}

}
