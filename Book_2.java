package library;

public class Book {
    private String title;
    public String author;
    String inventoryNumber;
    protected String shelf;
    private boolean borrowed;
    private static int createdCount = 0;

    public Book(String title, String author) {
        this(title, author, "Без номера");
    }

    Book(String title, String author, String inventoryNumber) {
        this.title = title;
        this.author = author;
        this.inventoryNumber = inventoryNumber;
        this.shelf = "Не назначена";
        this.borrowed = false;
        createdCount++;
    }

    protected Book(String title) {
        this(title, "Неизвестен");
    }

    private Book() {
        this("Демонстрационная книга", "Неизвестен");
    }

    public boolean borrow() {
        if (canBorrow()) {
            borrowed = true;
            return true;
        }
        return false;
    }

    public boolean giveBack() {
        if (borrowed) {
            borrowed = false;
            return true;
        }
        return false;
    }

    private boolean canBorrow() {
        return !borrowed;
    }

    public String getTitle() {
        return title;
    }

    public void printInfo() {
        System.out.println("Название: " + title
                + ", автор: " + author
                + ", номер: " + inventoryNumber
                + ", полка: " + shelf
                + ", состояние: " + (borrowed ? "Выдана" : "Свободна"));
    }

    void assignInventoryNumber(String number) {
        this.inventoryNumber = number;
    }

    protected void moveToShelf(String shelf) {
        this.shelf = shelf;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public static Book createDemo() {
        return new Book();
    }

    public static void checkAccessInside() {
        Book b = new Book("Название", "Автор");
        System.out.println(b.author);
        System.out.println(b.title);
        System.out.println(b.inventoryNumber);
        System.out.println(b.shelf);
        b.printInfo();
        System.out.println(b.canBorrow());
        b.assignInventoryNumber("B-010");
        b.moveToShelf("A1");
        new Book("Название", "Автор");
        new Book("Название", "Автор", "B-010");
        new Book("Название");
        new Book();
    }
}
