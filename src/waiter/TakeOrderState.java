package waiter;

import customer.Customer;
import utilities.Utilities;

public class TakeOrderState extends WaiterState {

	
	private Utilities util;

	public TakeOrderState(Waiter w, Customer u) {
		super(w);
		this.setCustomer(u);
		this.name = "take order user " + u.getUserName();
		this.start();
		util = Utilities.getInstance();
	}

	public void run() {
			int takeOrderTime = (6 - w.getSpeed()) * 1000;
			util.wait(takeOrderTime);
			getCustomer().getCustomerState().changeState();
			w.getWaiterState().changeStateWaitCook(this.getCustomer());
	}

	@Override
	public void changeState() {
		w.setWaiterState(new IdleState(w));
	}
	
	
}
