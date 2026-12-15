package animals;

public class Animal {
	private String name; 
	private int energy;

	public Animal(String name, int energy) {
		this.name = name;
		this.energy = energy;
	}

	public Animal(String name) {
		this(name, 50);
	}

	public void feed(int amount) {
		if (amount > 0) {
			this.energy = Math.min(100, this.energy + amount);
		}
	}

	public void rest() {
		this.energy = Math.min(100, this.energy + 10);
	}

	protected boolean spendEnergy(int amount) {
		if (amount > 0 && !((this.energy - amount) < 0)) {
			this.energy -= amount;
			return true;
		}
		return false;
	}

	public boolean play() {
		return spendEnergy(10);	
	}

	public void makeSound() {
		System.out.println("Животное издаёт звук");
	}

	public void printInfo() {
		System.out.println(name + " " + energy);
	}

	// геттеры
	public String getName() {
		return this.name;
	}

	public int getEnergy() {
		return this.energy;
	}
	//
}