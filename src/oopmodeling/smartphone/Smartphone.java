package oopmodeling.smartphone;
/**
 * 
 * @author Alvaro
 *3 dic 2026
 */
public class Smartphone {
	//The smartphone class has a battery property
    private Battery battery;
    private String brand;

    //constructor of class "Smartphone"
    public Smartphone(Battery battery, String brand) {
        this.battery = battery;
        this.brand = brand;
    }

    //methods
    public void turnOn() {
        if (battery.isEmpty()) {
            System.out.println("the phone can't start, no battery");
        } else {
            System.out.println("the phone " + brand + " is on");
        }
    }

    public void usePhone(int minutes) {
        battery.use(minutes);
        System.out.println(brand + " battery: " + battery.getLevel() + "%");
    }

}
