package chef;

import customer.Customer;
import restaurant.Restaurant;
import waiter.Waiter;

public abstract class ChefState extends Thread {
	
	// Components
	
	public Chef c;
	public String name;
	private Customer customer;
	private Waiter waiter;
	Restaurant restaurant = Restaurant.getInstance();
	
	private boolean runnable;
	
	
	// Getter and Setter
	
	
	public boolean isRunnable() {
		return runnable;
	}

	public void setRunnable(boolean runnable) {
		this.runnable = runnable;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Waiter getWaiter() {
		return waiter;
	}

	public void setWaiter(Waiter waiter) {
		this.waiter = waiter;
	}
	
	public ChefState(Chef c)
	{
		this.c = c;
	}
	
	public String getStateName()
	{
		return name;
	}
	
	
	// Chef State Methods
	
	
	public void changeCookState(Customer u)
	{
		c.setChefState(new CookState(u, c));
	}
	
	public void changeDoneState(Customer u)
	{
		c.setChefState(new DoneState(c, u));
	}
	
	
	// Abstract
	
	
	public abstract void changeState();
	

}
