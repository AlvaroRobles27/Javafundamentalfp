package oopmodeling.smartphone;
/**
 * 
 * @author Alvaro
 *3 dic 2026
 */
public class Battery {
	private int level;

    //constructor of class "Battery"
    public Battery(int level) {
        this.level = level;
    }

    //methods
    public void use(int amount) {
        level = level - amount;
    }

    public void charge(int amount) {
        level = level + amount;
    }

    public boolean isEmpty() {
        return level <= 0;
    }

    public int getLevel() {
        return level;
    }
}
