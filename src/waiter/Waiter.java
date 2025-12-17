package waiter;

import chef.Chef;
import customer.Customer;
import employee.Employee;
import employee.EmployeeInterface;
import mediator.Mediator;
import restaurant.Restaurant;

public class Waiter extends Employee implements EmployeeInterface {
	
	
	private WaiterState waiterState;
	private Restaurant restaurant = Restaurant.getInstance();

	
	public Waiter(String name) {
		super(name);
		this.waiterState = new IdleState(this);
	}
	
	
	@Override
	public void joinRoom(Mediator room) {
		this.room = room;
		this.room.addWaiter(this);
	}
	

	@Override
	public void recieveSignal(Customer user, String msg) {
		
		if (this.getWaiterState().getStateName().equals("idle")) {
			
			if (user.getCustomerState().getStateName().equals("wait food waiter")) {
				
				if (msg.contains("wait food bring by")) {
					String[] splitMessage = msg.split("#", 10);
					String chefInitial = splitMessage[1];
					Chef c = restaurant.findChef(chefInitial);
					user.getCustomerState().setWaiter(this);
					this.getWaiterState().changeStateBringOrder(c, user);
				}
				
			}
			
			if (user.getCustomerState().getStateName().equals("order food")) {
				
				if (msg.equals("order")) {
					this.getWaiterState().changeStateTakeOrder(user);
					user.getCustomerState().setWaiter(this);
					user.getCustomerState().setRunning(false); 
					user.getCustomerState().changeState();
				}
				
			}
			
		}
		
	}

	
	public void recieveServingFoodSignal(Chef chef, Customer user, String msg) {
		
		if (this.getWaiterState().getStateName().equals("idle") && msg.equals("done") && chef.getChefState().getStateName().contains("done")) {
			this.getWaiterState().changeStateServingFood(user);
			chef.getChefState().setRunnable(false);
			chef.getChefState().changeState();
		}
		
	}

	
	public void recieveSignal(Chef chef, String msg) {
		
	}
	

	public void sendChefSignal(String msg) {
		this.room.sendChefSignal(this, msg);
	}

	
	// Getter and Setter
	

	public WaiterState getWaiterState() {
		return waiterState;
	}


	public void setWaiterState(WaiterState waiterState) {
		this.waiterState = waiterState;
	}

	
}
