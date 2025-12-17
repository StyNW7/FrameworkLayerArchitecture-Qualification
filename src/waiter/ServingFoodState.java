package waiter;

import customer.Customer;
import utilities.Utilities;

public class ServingFoodState extends WaiterState {
	
	Utilities util;
	private Customer customer;
	
	public ServingFoodState(Waiter w, Customer u) {
		super(w);
		this.customer = u;
		this.name = "Serving food user " + u.getUserName();
		util = Utilities.getInstance();
		this.start();
	}

	public void run()
	{
		util.wait(1000);
		customer.getCustomerState().setRunning(false);
		customer.getCustomerState().changeState();
		this.changeState();
	}
	
	@Override
	public void changeState() {
		w.setWaiterState(new IdleState(w));
	}

}
