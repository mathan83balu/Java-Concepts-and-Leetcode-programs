package methodreference;

import java.io.File;
import java.io.FileFilter;

public class Runner {
	
	public static void usingmethodreference() {
		
		File[] f=new File("C:\\Users\\user\\Desktop").listFiles(File::isHidden);
  		
        for(File g:f) {
			
			System.out.println(g.getName());
		}
		
	}
	
	public static void usingLambdareference() {
		
		FileFilter IF=(file)->{return file.isHidden();};
		File[] f=new File("C:\\Users\\user\\Desktop").listFiles(IF);
		
        for(File g:f) {
			
			System.out.println(g.getName());
		}
        
        Comparable<T>
		
	}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		File[] f=new File("C:\\Users\\user\\Desktop").listFiles(new FileFilter() {
			
			@Override
			public boolean accept(File pathname) {
				// TODO Auto-generated method stub
				return pathname.isHidden();
			}
		});
		
		for(File g:f) {
			
			System.out.println(g.getName());
		}
		
		Runner.usingmethodreference();
		Runner.usingLambdareference();
	}

}
