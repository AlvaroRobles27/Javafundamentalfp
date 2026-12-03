package oopmodeling.objectinteraction;
/**
 * 
 * @author Alvaro
 *3 dic 2026
 */
public class Main {
	
	public static void main(String[] args) {
		Engine engine = new Engine(1000, false);
		Car car = new Car(engine, null);
		System.out.println(engine.isRunning());
		car.startCar();
		System.out.println(engine.isRunning());
		car.stopCar();
		System.out.println(engine.isRunning());
	}

}
