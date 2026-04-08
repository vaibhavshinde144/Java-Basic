package assignment;

public class BankAccount {
	private int customerId;
	private String customerName;
	private String customerAddress;
	private long accountNumber;
	private String currency;
	private double accountBalance;
	
	public BankAccount(int customerId, String customerName, String customerAddress, long accountNumber, String currency,
			double accountBalance) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.customerAddress = customerAddress;
		this.accountNumber = accountNumber;
		this.currency = currency;
		this.accountBalance = accountBalance;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}

	@Override
	public String toString() {
		return "BankAccount [customerId=" + customerId + ", customerName=" + customerName + ", customerAddress="
				+ customerAddress + ", accountNumber=" + accountNumber + ", currency=" + currency + ", accountBalance="
				+ accountBalance + "]";
	}
	
	
	

}
