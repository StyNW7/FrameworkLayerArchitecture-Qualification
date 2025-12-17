package waiter;

import chef.Chef;
import customer.Customer;
import utilities.Utilities;

public class BringOrderState extends WaiterState {
	
	private Utilities util;
	
	public BringOrderState(Waiter w, Chef c, Customer u) {
		
		super(w);
		util = Utilities.getInstance();
		setCustomer(u);
		setChef(c);
		this.name = "Bring order from [" + c.getName() + "] to [" + u.getUserName() + "]";
		this.start();
		
	}
	
	public void run()
	{
		
		util.wait(1000);
		
		if(!restaurant.ifUserExist(getCustomer()))
		{
			changeState();
		}
		
		if(getChef().getChefState().getStateName().equals("idle"))
		{
			getCustomer().getCustomerState().setChef(getChef());
			getCustomer().getCustomerState().changeState();
			getChef().getChefState().changeCookState(getCustomer());
			this.changeState();
		}
		
		else if(getChef().getChefState().getStateName().contains("done")) {
			getCustomer().getCustomerState().setChef(getChef());
			getCustomer().getCustomerState().changeState();
			getChef().getChefState().changeCookState(getCustomer());
			w.getWaiterState().changeStateServingFood(getCustomer());
		}
		
	}

	
	@Override
	public void changeState() {
		this.setRunnable(false);
		w.setWaiterState(new IdleState(w));
	}
	
}
