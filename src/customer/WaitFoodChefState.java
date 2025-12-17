package customer;

import chef.Chef;
import utilities.Utilities;

public class WaitFoodChefState extends CustomerState {
	
	private Utilities util = Utilities.getInstance();
	
	public WaitFoodChefState(Customer u, Chef c) {
		super(u);
		setChef(c);
		String status = "wait food chef " + c.getName();
		this.setStateName(status);
		running = true;
		this.start();
	}

	public void run()
	{
		while(running)
		{
			util.wait(4000);
			u.minusTolerance(1);
		}
		changeState();
	}
	
	@Override
	public void changeState() {
		u.setState(new WaitFoodWaiterState(u, getChef()));
	}

}
