package org.java.basic.qa;

public class PojoCust {
	private int custid;
	private String firstname;
	private String lastname;
	private String emailid;
	private String cellno;
	public PojoCust(int custid, String firstname, String lastname, String emailid, String cellno) {
		super();
		this.custid = custid;
		this.firstname = firstname;
		this.lastname = lastname;
		this.emailid = emailid;
		this.cellno = cellno;
	}
	public PojoCust()
	{
		
	}
	public int getCustid() {
		return custid;
	}
	public void setCustid(int custid) {
		this.custid = custid;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getCellno() {
		return cellno;
	}
	public void setCellno(String cellno) {
		this.cellno = cellno;
	}
	@Override
	public String toString() {
		return "PojoCust [custid=" + custid + ", firstname=" + firstname + ", lastname=" + lastname + ", emailid="
				+ emailid + ", cellno=" + cellno + "]";
	}
	
	

}
