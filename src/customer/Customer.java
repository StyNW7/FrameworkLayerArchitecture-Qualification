package customer;

import employee.Employee;
import mediator.Mediator;
import utilities.Utilities;

public class Customer {
	
	// Components
	
	private Utilities util = Utilities.getInstance();
	
	private CustomerState state;
	private String name;
	private Integer tolerance;
	
	Mediator room;
	private boolean isServe;
	
	
	// Constructor
	

	public Customer(String name)
	{
		this.isServe = false;
		this.name = name;
		this.state = new OrderState(this);
	}
	
	
	// Getter and Setter
	
	
	public boolean served()
	{
		return isServe;
	}
	
	public void isServe() {
		this.isServe = true;
	}
	
	public void notServe()
	{
		this.isServe = false;
	}
	
	public synchronized void minusTolerance(int mins) {
		tolerance -= mins;
	}
	
	public String getUserName() {
		return name;
	}

	public void setUserName(String name) {
		this.name = name;
	}

	public synchronized int getTolerance() {
		return tolerance;
	}

	public synchronized void setTolerance(int tolerance) {
		this.tolerance = tolerance;
	}
	
	public void joinRoom(Mediator room)
	{
		this.room = room;
		this.room.addCustomer(this);
	}
	
	public void unJoinRoom(Mediator room)
	{
		this.room = room;
		this.room.removeCustomer(this);
	}

	
	public void sendSignal(String msg) {
		this.room.sendChefSignal(this, msg);
		this.room.sendWaiterSignal(this, msg);
	}
	
	public void sendWaiterSignal(String msg)
	{
		this.room.sendWaiterSignal(this, msg);
	}
	
	public void sendChefSignal(String msg)
	{
		this.room.sendChefSignal(this, msg);
	}
	
	public void recieveSignal(Employee employee, String msg)
	{
		
	}
	
	public void setState(CustomerState s)
	{
		this.state = s;
	}
	
	public CustomerState getCustomerState()
	{
		return this.state;
	}
	

}
