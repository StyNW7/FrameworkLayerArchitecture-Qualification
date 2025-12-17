package employee;

import mediator.Mediator;
import customer.Customer;

public interface EmployeeInterface {
	
	public void joinRoom(Mediator room);
	public void recieveSignal(Customer user, String msg);

}
