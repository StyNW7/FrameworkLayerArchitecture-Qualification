package waiter;

import customer.Customer;
import utilities.Utilities;

public class WaitCookState extends WaiterState {
	
	private Utilities util;

	public WaitCookState(Waiter w, Customer u) {
		super(w);
		this.setCustomer(u);
		this.util = Utilities.getInstance();
		this.name = "wait cook";
		setRunnable(true);
		this.start();
	}

	public void run() {
		while (isRunnable()) {
			util.wait(1000);
			w.sendChefSignal("wait cook");
			if (getChef() != null) {
				w.getWaiterState().changeStateBringOrder(getChef(), getCustomer());
			}
		}
	}

	@Override
	public void changeState() {
		w.setWaiterState(new IdleState(w));
	}

}
