package restaurant;

import java.util.Vector;

import chef.Chef;
import mediator.Room;
import customer.Customer;
import waiter.Waiter;
import utilities.Utilities;

public class Restaurant {
	
	private static Restaurant restaurantInstance;
	private Utilities util = Utilities.getInstance();
	
	
	// Restaurant Components
	
	private String name;
	
	private int chair;
	private int money;
	private int score;
	
	private Vector<Waiter> waiterList = new Vector<>();
	private Vector<Chef> chefList = new Vector<>();
	private Vector<Customer> customerList = new Vector<>();
	
	
	// Design Pattern: State and Mediator
	
	
	RestaurantState state;
	Room room;
	
	
	public static Restaurant getInstance() {
		if (restaurantInstance == null) restaurantInstance = new Restaurant();
		return restaurantInstance;
	}
	
	
	// For Default Component Methods
	
	
	// Restaurant Money
	
	
	public void addMoney(int addedMoney)
	{
		money += addedMoney;
	}
	
	public void addScore(int addedScore)
	{
		score += addedScore;
	}
	
	
	// Init the restaurant
	
	
	public void build(String name)
	{
		this.name = name;
		chair = 4;
		score = 0;
		money = 1300;
		state = new ActiveState(this);
	}
	
	
	// Employee Methods
	
	
	public void generateEmployee(String str)
	{	
		
		String employeeName;
		boolean isExist;
		
		do {			
			employeeName = util.generateInitial();
			isExist = validateIfExist(employeeName);
		} 
		
		while (isExist);
		
		if(str.equalsIgnoreCase("chef"))
		{
			chefList.add(new Chef(employeeName));
		}
		
		else if(str.equalsIgnoreCase("waiter"))
		{
			waiterList.add(new Waiter(employeeName));
		}
		
	}
	
	
	// Validate the Initial
	
	
	public boolean validateIfExist(String initial)
	{
		
		for (Chef chef : chefList) {
			if(chef.getName().equals(initial))
				return true;
		}
		
		for (Waiter waiter : waiterList) {
			if(waiter.getName().equals(initial))
				return true;
		}
		
		for (Customer customer : customerList) {
			if(customer.getUserName().equals(initial))
				return true;
		}
		
		return false;
		
	}
	
	
	// Customer Methods
	
	
	public void newCustomer(Customer customer)
	{
		
		customer.joinRoom(this.room);
		customerList.add(customer);
		
	}
	
	
	public void done(String userInitial)
	{
		int idx = 0;
		for (Customer curr : customerList) {
			if(curr.equals(userInitial))
			{
				customerList.remove(idx);
				break;
			}
			idx += 1;
		}
	}
	
	
	// Checking Functions
	
	
	public int howManyEmployee()
	{
		return howManyChef() + howManyCustomer();
	}
	
	
	public int getUserLength()
	{
		return customerList.size();
	}
	
	
	// Room Mediator Functions
	
	
	public void createNewRoom()
	{
		room = new Room();
	}
	
	
	public void updateRoom()
	{
		
		if(room == null)
		{
			return;
		}
		
		for (Chef chef : chefList) {
			chef.joinRoom(room);
		}
		for (Waiter waiter : waiterList) {
			waiter.joinRoom(room);
		}
		for (Customer customer : customerList) {
			customer.joinRoom(room);
		}
		
	}
	
	
	// User Manager
	
	
	public Chef findChef(String initial)
	{
		for (Chef chef : chefList) {
			if(chef.getName().equals(initial))
				return chef;
		}
		return null;
	}
	
	
	public Customer findUser(String name)
	{
		for (Customer customer : customerList) {
			if(customer.getUserName().equals(name))
			{
				return customer;
			}
		}
		return null;
	}
	
	
	public void removeCustomer(Customer c)
	{
		if(customerList.contains(c))
		{			
			room.removeCustomer(c);
			customerList.remove(c);
		}
	}
	
	
	public boolean ifUserExist(Customer customer)
	{
		
		for (Customer currCustomer : customerList) {
			if(currCustomer.getUserName().equals(customer.getUserName()))
				return true;
		}
		
		return false;
		
	}
	
	
	// Getter and Setter Functions for Restaurant
	
	
	public int howManyWaiter()
	{
		return waiterList.size();
	}
	
	public int howManyChef()
	{
		return chefList.size();
	}
	
	public int howManyCustomer()
	{
		return customerList.size();
	}
	
	public int getChair() {
		return chair;
	}

	public void setChair(int chair) {
		this.chair = chair;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	
	// User List Getter and Setter
	

	public Vector<Waiter> getWaiterList() {
		return waiterList;
	}


	public void setWaiterList(Vector<Waiter> waiterList) {
		this.waiterList = waiterList;
	}


	public Vector<Chef> getChefList() {
		return chefList;
	}


	public void setChefList(Vector<Chef> chefList) {
		this.chefList = chefList;
	}


	public Vector<Customer> getCustomerList() {
		return customerList;
	}


	public void setCustomerList(Vector<Customer> customerList) {
		this.customerList = customerList;
	}
	

}
