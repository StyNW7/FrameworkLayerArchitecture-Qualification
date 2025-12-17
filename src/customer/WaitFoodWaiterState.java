package customer;

import chef.Chef;
import utilities.Utilities;

public class WaitFoodWaiterState extends CustomerState {
	
	private boolean running;
	private Utilities util = Utilities.getInstance();
	
	public WaitFoodWaiterState(Customer u, Chef c) {
		super(u);
		this.setChef(c);
		this.setStateName("wait food waiter");
		running = true;
		this.start();
	}
	
	// Tolerance -1 every 4s
	
	public void run() {
		while(running) {
			u.sendWaiterSignal("wait food bring by waiter#" + getChef().getName());
			util.wait(4000);
			u.minusTolerance(1);
		}
	}

	@Override
	public void changeState() {
		u.setState(new EatState(u, getChef()));
	}

}
