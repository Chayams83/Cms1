package nceh.cms1;


public interface custservices {

	void custAdd();
	
	customer custSearch(int id);
	
	
	void removecustomer(int custId);
	
	void printcust();
	
}
