package javatutorial;

import java.util.Arrays;

public class Learning {

	/*
	int a[][]={{1,1,1},{2,2,2},{3,3,3}};    
    int b[][]={{1,1,1},{2,2,2},{3,3,3}};   
    int c[][]=new int[3][3];
    public void printarray(){
        
        
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                c[i][j]=0;
                for(int k=0;k<3;k++){
                    c[i][j]+=a[i][k]*b[k][j];
                    
                    }            
                                    
                System.out.print(c[i][j]);
            }
            
            System.out.println();

        }
        
        
       
    }
    
    */
	
	public enum direction {
		
		NORTH(15),SOUTH(12),WEST(13),EASE(45),HSDF(46);
        
		private final int km;
		direction(int km) {
			
			this.km=km;
			// TODO Auto-generated constructor stub
		}
	}
	static int  count=0;
	
	public static int sum() {
		
		count++;
		
		if (count <5) {
			
			System.out.println("recursive");
			
			
			
			
			
		}
		sum();
		return count;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Learning m=new Learning();
		
		
		
		for(direction d:direction.values()) {
			System.out.println(d.SOUTH.equals(d.WEST));
		}
		
		//int result=sum();
		//System.out.println(result);
		
	}
	

}
