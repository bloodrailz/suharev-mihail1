class NotEnoughSeatsException extends Exception {
    public NotEnoughSeatsException(String message) {
        super(message);
    }
}

class BookingDesk {
    private int freeSeats;

    public BookingDesk(int initialFreeSeats) {
        if (initialFreeSeats < 0) {
            throw new IllegalArgumentException("Начальное количество мест не может быть отрицательным.");
        }
        this.freeSeats = initialFreeSeats;
    }

    public int getFreeSeats() {
        return freeSeats;
    }

    public void reserve(int count) throws NotEnoughSeatsException {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество бронируемых мест должно быть положительным (передано: " + count + ").");
        }
        if (count > freeSeats) {
            throw new NotEnoughSeatsException(
                "Недостаточно свободных мест: запрошено " + count + ", доступно " + freeSeats + "."
            );
        }
        freeSeats -= count;
    }
}

public class BookingApp {
    public static void main(String[] args) {
        BookingDesk desk = new BookingDesk(5);
        int[] requests = {2, 10, -1, 3};

        for (int count : requests) {
            System.out.println("Попытка забронировать мест: " + count);
            try {
                desk.reserve(count);
                System.out.println("Бронирование успешно.");
            } catch (NotEnoughSeatsException e) {
                System.out.println("Отказ (недостаточно мест): " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Отказ (некорректный запрос): " + e.getMessage());
            } finally {
                System.out.println("Запрос обработан");
            }
            System.out.println("Осталось свободных мест: " + desk.getFreeSeats());
            System.out.println("---");
        }
    }
}
