package customer;

import utilities.Utilities;

public class WaitFoodState extends CustomerState {

	Utilities util = Utilities.getInstance();
	
	public WaitFoodState(Customer u) {
		super(u);
		this.setStateName("wait food");
		running = true;
		this.start();
	}
	
	// Tolerance -1 every 4s
	
	public void run()
	{
		while(running)
		{
			util.wait(4000);
			u.minusTolerance(1);
		}
	}

	@Override
	public void changeState() {
		u.setState(new WaitFoodChefState(u, getChef()));
	}
	
}
