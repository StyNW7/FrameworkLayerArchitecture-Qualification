package chef;

import waiter.Waiter;
import customer.Customer;
import employee.Employee;
import employee.EmployeeInterface;
import mediator.Mediator;

public class Chef extends Employee implements EmployeeInterface {
	
	
	private ChefState chefState;
	private Integer speed;
	private Integer skill;
	
	
	public Chef(String name) {
		super(name);
		this.chefState = new IdleState(this);
		this.speed = 1;
		this.skill = 1;
	}

	@Override
	public void joinRoom(Mediator room) {
		this.room = room;
		this.room.addChef(this);
	}

	@Override
	public void recieveSignal(Customer user, String msg) {

	}

	public void recieveSignal(Waiter waiter, String msg) {
		
		String stateName = this.getChefState().getStateName();
		
		if (stateName.equals("done") || stateName.equals("idle")) {
			if (msg.equals("wait cook")) {
				waiter.getWaiterState().thereIsAChef(this);
				waiter.getWaiterState().setRunnable(false);
			}
		}
		
	}
	
	
	public void sendWaiterServingFoodSignal(Customer customer, String msg){
		this.room.sendWaiterServingFoodSignal(this, customer, msg);
	}
	
	
	// Getter and Setter
	

	public ChefState getChefState() {
		return chefState;
	}

	public void setChefState(ChefState chefState) {
		this.chefState = chefState;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(Integer speed) {
		this.speed = speed;
	}

	public Integer getSkill() {
		return skill;
	}

	public void setSkill(Integer skill) {
		this.skill = skill;
	}
	

}
