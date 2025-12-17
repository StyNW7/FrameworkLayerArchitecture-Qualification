package customer;

import chef.Chef;
import main.Game;
import utilities.Utilities;

public class EatState extends CustomerState {
	
	private Utilities util = Utilities.getInstance();
	private Game game;
	
	public EatState(Customer u, Chef c) {
		super(u);
		setChef(c);
		this.game = Game.getInstance();
		this.setStateName("eat");
		this.start();
	}
	
	public void run()
	{
		util.wait(6000);
		this.changeState();
	}

	@Override
	public void changeState() {
		game.userDoneEat(getChef(), u);
	}
	
}
