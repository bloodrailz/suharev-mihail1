package app;

import animals.Animal;
import animals.Dog;
import animals.Cat;

public class Main {
	public static void main(String[] args) {
		Animal[] animals = {
			new Animal("Маркунянец", 35),
			new Dog("Бобик", 45),
			new Cat("Васечка")
		};

		for (Animal animal : animals) {
			animal.printInfo();
			animal.makeSound();

			int games = 0;
			while (animal.play()) {
				games++;
			}

			animal.feed(25);
			animal.rest();

			System.out.println(games);
			animal.printInfo();
		}

		Animal overfed = new Animal("Толстяк", 90);
		overfed.feed(30);
		System.out.println(overfed.getEnergy());

		Animal picky = new Animal("Нехочуха", 60);
		picky.feed(-15);
		picky.feed(0);
		System.out.println(picky.getEnergy());

		Dog tiredDog = new Dog("Рекс", 20);
		boolean firstPlay = tiredDog.play();
		int energyAfterFirst = tiredDog.getEnergy();
		boolean secondPlay = tiredDog.play();
		System.out.println("" + firstPlay + energyAfterFirst + secondPlay);

		Dog dog1 = new Dog("Барбос", 50);
		Dog dog2 = new Dog("Тузик", 50);
		dog1.play();
		System.out.println(dog1.getEnergy()+ dog2.getEnergy());
	}
}