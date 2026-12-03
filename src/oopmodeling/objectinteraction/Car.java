package oopmodeling.objectinteraction;
/**
 * 
 * @author Alvaro
 *1 dic 2026
 */
public class Car {
	
	//The car class has an engine property
	private Engine engine;
	
	private String brand;
	//constructor of class "Car"
	public Car(Engine engine, String brand) {
		this.engine = engine;
		this.brand = brand;
	}
	
	//methods
	void startCar() {
		engine.start();
	}
	
	//Implement the method of stopping a car
	void stopCar() {
		engine.stop();
	}
}
