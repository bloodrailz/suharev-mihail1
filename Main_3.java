package app;

import library.Book;
import library.LibraryDesk;

public class Main {

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("access")) {
            accessExperiments();
            return;
        }
        mainScenario();
    }

    private static void mainScenario() {
        Book hobbit1 = new Book("Хоббит", "Толкин");
        Book hobbit2 = new Book("Хоббит", "Толкин");
        Book island = LibraryDesk.prepareBook("Остров сокровищ", "Стивенсон", "B-003", "A2");
        Book demo = Book.createDemo();

        System.out.println("=== Шаг 1: все книги ===");
        hobbit1.printInfo();
        hobbit2.printInfo();
        island.printInfo();
        demo.printInfo();
        System.out.println("Создано объектов: " + Book.getCreatedCount());

        System.out.println("\n=== Шаг 2: выдача первого экземпляра ===");
        System.out.println("borrow() #1 первого: " + hobbit1.borrow());
        System.out.println("borrow() #2 первого: " + hobbit1.borrow());

        System.out.println("\n=== Шаг 3: состояние двух экземпляров ===");
        hobbit1.printInfo();
        hobbit2.printInfo();

        System.out.println("\n=== Шаг 4: выдача второго экземпляра ===");
        System.out.println("borrow() второго: " + hobbit2.borrow());

        System.out.println("\n=== Шаг 5: возврат первого экземпляра ===");
        System.out.println("giveBack() #1 первого: " + hobbit1.giveBack());
        System.out.println("giveBack() #2 первого: " + hobbit1.giveBack());

        System.out.println("\n=== Шаг 6: состояние двух экземпляров ===");
        hobbit1.printInfo();
        hobbit2.printInfo();

        Book sameBook = hobbit1;

        System.out.println("\n=== Шаг 8: две ссылки на один объект ===");
        System.out.println("borrow() через sameBook: " + sameBook.borrow());
        System.out.println("borrow() через hobbit1:  " + hobbit1.borrow());

        System.out.println("\n=== Шаг 9: счетчик ===");
        System.out.println("Создано объектов: " + Book.getCreatedCount());
    }

    private static void accessExperiments() {
        Book b = new Book("Название", "Автор");
        System.out.println(b.author);
        b.printInfo();
        new Book("Название", "Автор");

        Book.checkAccessInside();
        LibraryDesk.checkAccess();
    }
}
