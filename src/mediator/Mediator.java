package mediator;

import chef.Chef;
import employee.Employee;
import customer.Customer;
import waiter.Waiter;

public abstract class Mediator {
	
	// Send Signal Mediator for User
	
	public abstract void sendCustomerSignal(Employee employee, String msg);
	
	// Send Signal Mediator for Chef
	
	public abstract void sendChefSignal(Customer customer, String msg);
	public abstract void sendChefSignal(Waiter waiter, String msg);
	
	// Send Signal Mediator for Waiter
	
	public abstract void sendWaiterSignal(Customer customer, String msg);
	public abstract void sendWaiterServingFoodSignal(Chef chef, Customer customer, String msg);
	public abstract void sendWaiterSignal(Chef chef, String msg);
	
	// User Manager
	
	public abstract void addCustomer(Customer customer);
	public abstract void removeCustomer(Customer customer);
	
	public abstract void addChef(Chef chef);
	public abstract void addWaiter(Waiter waiter);

}
