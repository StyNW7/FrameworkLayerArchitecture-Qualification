package mediator;

import java.util.Vector;

import customer.Customer;
import chef.Chef;
import employee.Employee;
import waiter.Waiter;

public class Room extends Mediator {
	
	// Attributes
	
	Vector<Customer> userList;
	Vector<Chef> chefList;
	Vector<Waiter> waiterList;
	
	
	// Methods
	
	
	public Room()
	{
		userList = new Vector<Customer>();
		chefList = new Vector<Chef>();
		waiterList = new Vector<Waiter>();
	}
	
	
	// User Manager
	

	@Override
	public void addCustomer(Customer customer) {
		for (Customer currUser : userList) {
			if(customer.equals(currUser))
			{
				return;
			}
		}
		userList.add(customer);
	}
	
	@Override
	public void removeCustomer(Customer customer) {
		if(userList.contains(customer))
		{			
			userList.remove(customer);
		}
	}
	
	@Override
	public void addChef(Chef chef) {
		for (Chef currChef : chefList) {
			if(chef.equals(currChef))
			{
				return;
			}
		}
		chefList.add(chef);
	}

	@Override
	public void addWaiter(Waiter waiter) {
		for (Waiter currWaiter : waiterList) {
			if(waiter.equals(currWaiter))
			{
				return;
			}
		}
		waiterList.add(waiter);
	}

	
	// Signal Manager
	
	
	// Chef
	

	@Override
	public void sendChefSignal(Customer customer, String msg) {
		for (Chef chef : chefList) {
			chef.recieveSignal(customer, msg);
		}
	}

	
	@Override
	public void sendChefSignal(Waiter waiter, String msg) {
		for(Chef chef : chefList)
		{
			 chef.recieveSignal(waiter, msg);
		}
	}
	
	
	// Customer
	

	@Override
	public void sendCustomerSignal(Employee employee, String msg) {
		for (Customer customer : userList) {
			customer.recieveSignal(employee, msg);
		}
	}

	
	// Waiter
	

	@Override
	public void sendWaiterSignal(Customer customer, String msg) {
		for (Waiter waiter : waiterList) {
			waiter.recieveSignal(customer, msg);
		}
	}
	
	
	@Override
	public void sendWaiterSignal(Chef chef, String msg) {
		for (Waiter waiter : waiterList) {
			waiter.recieveSignal(chef, msg);
		}
	}


	@Override
	public void sendWaiterServingFoodSignal(Chef chef, Customer customer, String msg) {
		for (Waiter waiter : waiterList) {
			waiter.recieveServingFoodSignal(chef, customer, msg);
		}
		
	}
	

}
