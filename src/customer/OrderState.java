package customer;

import utilities.Utilities;

public class OrderState extends CustomerState {
	
	
	private Utilities util = Utilities.getInstance();
	
	public OrderState(Customer u) {
		super(u);
		this.setStateName("order food");
		running = true;
		this.start();
	}
	
	public void run() {
		while(running)
		{
			u.sendWaiterSignal("order");
			u.minusTolerance(1);
		}
	}
	
	@Override
	public void changeState() {
		u.setState(new OrderWaiterState(u, getWaiter()));
	}

}
