package chef;

public class IdleState extends ChefState {
	
	public IdleState(Chef c) {
		super(c);
		this.name = "idle";
	}
	
	@Override
	public void changeState() {
		c.setChefState(new IdleState(c));
	}

}
