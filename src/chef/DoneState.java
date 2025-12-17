package chef;

import customer.Customer;
import utilities.Utilities;

public class DoneState extends ChefState {
	
	Utilities util;
	
	public DoneState(Chef c, Customer u) {
		
		super(c);
		
		this.util = Utilities.getInstance();
		this.name = "done " + u.getUserName();
		
		this.setCustomer(u);
		this.setRunnable(true);
		this.start();
		
	}
	
	public void run()
	{
		
		while(isRunnable())
		{
			util.wait(500);
			c.sendWaiterServingFoodSignal(getCustomer(), "done");
			if(!restaurant.ifUserExist(getCustomer()))
			{
				changeState();
			}
		}
		
	}

	@Override
	public void changeState() {
		setRunnable(false);
		c.setChefState(new IdleState(c));
	}

}
