package oopmodeling.objectinteraction;
/**
 * 
 * @author Alvaro
 *1 dic 2026
 */
public class Engine {
	
	public int horsepower;
	
	private boolean isRunning = false;
	
	//behaviors or methods
	public void start() {
		
		isRunning = true;
	}
	
	public void stop() {
		
		isRunning = false;
		
	}

}
