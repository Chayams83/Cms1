package nceh.cms1;

public class customer {
	private int custID;
	private String custName;
	private String custPlace;
	private String custAdress;
	private String custEmail;
	private long Contact;
	
	public customer(int custID, String custName, String custPlace, String custAdress, String custEmail, long contact) {
		super();
		this.custID = custID;
		this.custName = custName;
		this.custPlace = custPlace;
		this.custAdress = custAdress;
		this.custEmail = custEmail;
		Contact = contact;
	}
	@Override
	public String toString() {
		return "customer [custID=" + custID + ", custName=" + custName + ", custPlace=" + custPlace + ", custAdress="
				+ custAdress + ", custEmail=" + custEmail + ", Contact=" + Contact + "]";
	}
	public int getCustID() {
		return custID;
	}
	public void setCustID(int custID) {
		this.custID = custID;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getCustPlace() {
		return custPlace;
	}
	public void setCustPlace(String custPlace) {
		this.custPlace = custPlace;
	}
	public String getCustAdress() {
		return custAdress;
	}
	public void setCustAdress(String custAdress) {
		this.custAdress = custAdress;
	}
	public String getCustEmail() {
		return custEmail;
	}
	public void setCustEmail(String custEmail) {
		this.custEmail = custEmail;
	}
	public long getContact() {
		return Contact;
	}
	public void setContact(long contact) {
		Contact = contact;
	}
	
	
	
	
}
	
