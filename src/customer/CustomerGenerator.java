package customer;

import main.Game;
import restaurant.Restaurant;
import utilities.Utilities;

public class CustomerGenerator extends Thread {
	

    private Restaurant restaurant = Restaurant.getInstance();
    private Utilities util = Utilities.getInstance();
    

    private static volatile CustomerGenerator customerGeneratorInstance;
    private volatile boolean running = true;
    
    
    public void notifyStart() {
    	this.start();
    }
    

    private CustomerGenerator() {}
    

    public static CustomerGenerator getInstance() {
    	
        if (customerGeneratorInstance == null) {
            synchronized (CustomerGenerator.class) {
                if (customerGeneratorInstance == null) {
                    customerGeneratorInstance = new CustomerGenerator();
                }
            }
        }
        
        return customerGeneratorInstance;
        
    }
    

    public void stopGenerator() {
        running = false;
    }

    @Override
    public void run() {
        try {
            while (running) {
                Thread.sleep(1000);

                if (!Game.getPause() && restaurant.getChair() > restaurant.howManyCustomer()) {
                    int randVal = util.rand(100);
                    if (randVal < 25) {
                        Customer u = new Customer(util.generateInitial());
                        u.setTolerance(util.rand(10));
                        restaurant.newCustomer(u);
                    }
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
