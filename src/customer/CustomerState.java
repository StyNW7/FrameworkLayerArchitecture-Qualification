package customer;

import chef.Chef;
import waiter.Waiter;

public abstract class CustomerState extends Thread {
	
	public Customer u;
	protected boolean running;
	private String name;

	private Chef chef;
	private Waiter waiter;
	
	public Waiter getWaiter() {
		return waiter;
	}

	public void setWaiter(Waiter waiter) {
		this.waiter = waiter;
	}

	public Chef getChef() {
		return chef;
	}

	public void setChef(Chef chef) {
		this.chef = chef;
	}

	
	public boolean isRunning() {
		return running;
	}

	public void setRunning(boolean running) {
		this.running = running;
	}

	public String getStateName() {
		return name;
	}
	
	public void setStateName(String str)
	{
		this.name = str;
	}
	
	public CustomerState(Customer u)
	{
		this.u = u;
	}
	
	public abstract void changeState();
	
}

