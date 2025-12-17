package main;

import restaurant.Restaurant;
import utilities.Highscore;
import utilities.Utilities;

public class Main {

	
	Restaurant restaurant = Restaurant.getInstance();
	Game game;
	Utilities util;
	Highscore highscore;
	
	
	boolean quitGame = false;

	
	public Main() {
		
		util = Utilities.getInstance();
		game = Game.getInstance();
		highscore = Highscore.getInstance();
		menu();
		if (quitGame) exit();
		
	}
	

	public void menu() {
		
		util.logoPrinting();
		util.clearScreen();
		int optMenu = game.gameMenu();
		util.clearScreen();
		
		switch (optMenu) {
		case 1:
			startGame();
			break;
		case 2:
			highScore();
			break;
		case 3:
			quitGame = true;
			break;
		}
		
	}
	
	
	public void exit()
	{	
		
		System.out.println("\r\n"
				+ "███╗░░██╗░██╗░░░░░░░██╗\r\n"
				+ "████╗░██║░██║░░██╗░░██║\r\n"
				+ "██╔██╗██║░╚██╗████╗██╔╝\r\n"
				+ "██║╚████║░░████╔═████║░\r\n"
				+ "██║░╚███║░░╚██╔╝░╚██╔╝░\r\n"
				+ "╚═╝░░╚══╝░░░╚═╝░░░╚═╝░░");
		
		System.out.println("\n\nThank you :)");
		System.out.println("~ NW");
		
		System.exit(0);
		
	}
	

	public void startGame() {
		
		game.createNewRoom();
		game.createRestaurant();
		
//		System.out.println("Error?");
		
		game.updateRoom();
		game.setRunnable(true);
		
//		System.out.println("Error2?");
		
		// Error saat mulai Thread lagi
		
		game.start(); 
		
//		System.out.println("Error3?");
		
		playGame();
		
	}
	

	public void playGame()
	{
		game.unpause();
		game.showStatus();
		util.nextLine();
		pauseGame();
	}
	
	
	public void pauseGame()
	{
		util.clearScreen();
		game.pause();
		util.wait(1000);
		pauseMenu();
	}
	
	
	public void pauseMenu()
	{
		int opt = game.pauseMenu();
		util.clearScreen();
		switch (opt) {
		case 1:
			playGame();
			break;
		case 2:
			upgradeRestaurant();
			break;
		case 3:
			closeBusiness();
			break;
		}
	}
	
	
	public void closeBusiness()
	{
		
		game.saveCurrentScore();
		
		util.clearScreen();
		
		highscore.sortScore();
		highscore.displayHighScore();
		
		exit();
		
//		game.interrupt();
//		menu();
		
	}
	
	
	public void upgradeRestaurant()
	{
		util.clearScreen();
		int option = -1;
		System.out.println("1. Increase Restaurant's Seat");
		System.out.println("2. Hire New Employee");
		System.out.println("3. Upgrade Waiter");
		System.out.println("4. Upgrade Cook");
		System.out.println("5. Back to Pause Menu");
		do {
			System.out.print(">> ");
			option = util.nextInt();
			util.nextLine();
		} while (option < 1 || option > 5);
		util.clearScreen();
		switch (option) {
		case 1:
			increaseSeat();
			break;
		case 2:
			hireNewEmployee();
			break;
		case 3:
			game.upgradeWaiter();
			break;
		case 4:
			game.upgradeCook();
			break;
		case 5: 
			break;
		}
		pauseMenu();
	}
	
	
	public void hireNewEmployee()
	{
		
		int opt;
		
		System.out.printf("1. Waiter [%d]\n", restaurant.howManyWaiter() * 150);
		System.out.printf("2. Chef [%d]\n", restaurant.howManyChef() * 200);
		
		do {
			System.out.print("Choose your option: ");
			opt = util.nextInt();
			util.nextLine();
		} 
		
		while (opt < 1 || opt > 2);
		
		switch (opt) {
		case 1:
			game.hireEmployee("waiter");
			break;
			
		case 2:
			game.hireEmployee("chef");
			break;
		}
		
	}
	
	
	public void increaseSeat()
	{
		int seat;
		
		do {
			System.out.printf("How many seats [%d / seat]: ", restaurant.getChair() * 100);
			seat = util.nextInt();
			util.nextLine();
		} while (seat < 1);
		
		game.increaseSeat(seat);
		util.nextLine();
		
	}
	
	
	public void highScore() {
		
		highscore.displayHighScore();
		System.out.print("\nPress enter to continue...");
		util.nextLine();
		
		menu();
		
	}
	
	
	public static void main(String[] args) {
		new Main();
	}

}
