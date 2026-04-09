package assignment;

public class ExceptionHandling {

	int a;
	
	public ExceptionHandling(int a) {
		this.a=a;
	}
	
	public static void main(String[] args) {
		ExceptionHandling no = new ExceptionHandling(10);
		int b = no.a;
		try {
		while(b>=0) {
			System.out.println(no.a/b);
			b--;
		}
		}
		catch(ArithmeticException e) {
		System.out.println("Error - "+no.a+" is divided by zero");	
		}
		finally {
			System.out.println("Program Ended");
		}
	}
}
