import java.util.Scanner;

public class ScheduleTerminal {
    public static void main(String[] args) {
        String[] destinations = {"Казань", "Москва", "Самара"};
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите номер направления (от 1 до 3): ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                String destination = destinations[choice - 1];
                System.out.println("Выбрано направление: " + destination);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число. Повторите ввод.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Ошибка: номер направления должен быть от 1 до 3. Повторите ввод.");
            }
        }

        scanner.close();
    }
}
