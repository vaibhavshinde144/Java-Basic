package assignment;

public class EncapsulationAssignment {

	public static void main(String[] args) {
		BankAccount BA = new BankAccount(889812, "Manish Yadav", "Mumbai", 972348345, "INR", 12335.78);
		System.out.println(BA.getCustomerId());
		
		System.out.println(BA.toString());
	
	
	}
}
