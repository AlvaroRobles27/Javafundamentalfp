package oopmodeling.smartphone;
/**
 * 
 * @author Alvaro
 *3 dic 2026
 */
public class Main {
	public static void main(String[] args) {
        Battery battery = new Battery(10);
        Smartphone phone = new Smartphone(battery, "Samsung");
        phone.turnOn();        // the phone Samsung is on
        phone.usePhone(10);    // Samsung battery: 0%
        phone.turnOn();        // the phone can't start, no battery
    }

}
