package employee;

import mediator.Mediator;

public class Employee {
	
	
	private String name;
	private int speed;
	public Mediator room;
	
	
	public Employee(String name) {
		super();
		this.name = name;
	}
	
	
	// Every Employee sendUserSignal
	
	
	public void sendUserSignal(String msg)
	{
		this.room.sendCustomerSignal(this, msg);
	}
	
	
	// Getter and Setter


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getSpeed() {
		return speed;
	}


	public void setSpeed(int speed) {
		this.speed = speed;
	}


	public Mediator getRoom() {
		return room;
	}


	public void setRoom(Mediator room) {
		this.room = room;
	}

}
