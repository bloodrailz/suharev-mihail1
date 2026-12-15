package library;

public class LibraryDesk {

    public static Book prepareBook(
            String title, String author, String inventoryNumber, String shelf) {
        Book book = new Book(title, author, inventoryNumber);
        book.moveToShelf(shelf);
        return book;
    }

    public static void checkAccess() {
        Book b = new Book("Название", "Автор");
        System.out.println(b.author);
        System.out.println(b.inventoryNumber);
        System.out.println(b.shelf);
        b.printInfo();
        b.assignInventoryNumber("B-010");
        b.moveToShelf("A1");
        new Book("Название", "Автор");
        new Book("Название", "Автор", "B-010");
        new Book("Название");
    }
}
