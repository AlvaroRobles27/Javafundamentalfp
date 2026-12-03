package oopmodeling.objectinteraction;
/**
 * 
 * @author Alvaro
 *1 dic 2026
 */
public class Engine {
	
	public int horsepower;
	
	private boolean isRunning = false;
	
	public Engine(int horse, boolean isRunning) {
		horsepower = horse;
		this.isRunning = isRunning;
	}
	
	//behaviors or methods
	public void start() {
		this.isRunning = true;
		System.out.println("the engine is started");
	}
	
	public void stop() {
		
		isRunning = false;
		
	}
	
	public boolean isRunning() {
		return isRunning;
	}

}
