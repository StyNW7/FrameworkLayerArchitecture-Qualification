package customer;

import utilities.Utilities;
import waiter.Waiter;

public class OrderWaiterState extends CustomerState {
	
	
	Utilities util;
	
	public OrderWaiterState(Customer u, Waiter w) {
		super(u);
		this.util = Utilities.getInstance();
		this.setWaiter(w);
		this.setStateName("order food by " + w.getName());
		getWaiter().getWaiterState().changeStateTakeOrder(this.u);
	}		
	
	@Override
	public void changeState() {
		u.setState(new WaitFoodState(u));
	}

}
