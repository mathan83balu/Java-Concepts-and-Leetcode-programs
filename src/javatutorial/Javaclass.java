package javatutorial;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;

public class Javaclass {

	static ArrayList l=new ArrayList();
	static List m=new ArrayList();
	static LinkedList ll=new LinkedList();
	static HashSet hs=new HashSet();
	static LinkedHashSet lhs=new LinkedHashSet();
	static TreeSet ts=new TreeSet();
	static Map<Integer,String> mp=new HashMap<Integer, String>();
	static TreeMap<Integer,String> tm=new TreeMap<Integer, String>();


 public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, CloneNotSupportedException {
		// TODO Auto-generated method stub
   
	 
	 
	 l.add(20);
	 l.add(25);
	 
	 l.forEach(num-> System.out.println(num));
	 mp.put(1, "mathan");
	 mp.put(3, "priya");
	 mp.put(4, "mangal");
	 mp.put(7, null);
	 mp.put(6, null);
	 
	
	   System.out.println(mp);
	   
	  
	   
	   for(Map.Entry<Integer, String> m:mp.entrySet()) {
		   
		   System.out.println(m.getKey()+" "+m.getValue());
		   
	   }

   }
}
