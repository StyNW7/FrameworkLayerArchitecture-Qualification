package chef;

import customer.Customer;
import utilities.Utilities;

public class CookState extends ChefState {
	
	private Utilities util;
	
	public CookState(Customer u, Chef c) {
		
		super(c);
		util = Utilities.getInstance();
		this.setCustomer(u);
		this.name = "cook " + u.getUserName();
		this.start();
		
	}

	public void run(){
		
		int waitTime = (6 - c.getSpeed()) * 1000;
		util.wait(waitTime);
		
		getCustomer().getCustomerState().setChef(c);
		getCustomer().getCustomerState().setRunning(false);
		getCustomer().getCustomerState().changeState();
		
		this.changeDoneState(getCustomer());
		
	}
	
	@Override
	public void changeState() {
		c.setChefState(new IdleState(c));
	}

}
