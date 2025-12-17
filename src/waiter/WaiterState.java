package waiter;

import chef.Chef;
import customer.Customer;
import restaurant.Restaurant;

public abstract class WaiterState extends Thread {

	public Waiter w;
	public String name;
	private Chef chef;
	private Customer customer;
	Restaurant restaurant = Restaurant.getInstance();
	
	private boolean runnable;
	
	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public boolean isRunnable() {
		return runnable;
	}
	
	public Chef getChef() {
		return chef;
	}

	public void setChef(Chef chef) {
		this.chef = chef;
	}

	public void setRunnable(boolean runnable) {
		this.runnable = runnable;
	}
	
	public void thereIsAChef(Chef chef) {
		this.chef = chef;
	}
	
	public WaiterState(Waiter w)
	{
		this.w = w;
	}
	
	public String getStateName()
	{
		return name;
	}
	
	public void changeStateTakeOrder(Customer u)
	{
		w.setWaiterState(new TakeOrderState(this.w, u));
	}
	
	public void changeStateWaitCook(Customer u)
	{
		w.setWaiterState(new WaitCookState(this.w, u));
	}
	
	public void changeStateBringOrder(Chef c, Customer u)
	{
		w.setWaiterState(new BringOrderState(this.w, c, u));
	}
	
	public void changeStateServingFood(Customer u)
	{
		w.setWaiterState(new ServingFoodState(this.w,  u));
	}
	
	public abstract void changeState();
	
}
