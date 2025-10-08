package java8learning;

public class Runnner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Parent p=new Parent() {
			
			@Override
			public void findpartner() {
				
				System.out.println("let me find my partner");
				
			}
		};
		
		p.findpartner();
	}

}
