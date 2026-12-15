import java.util.Scanner;

record Parcel(String address, int weight) {
    Parcel {
        if (address == null) {
            throw new IllegalArgumentException("Адрес не может быть null.");
        }
        String normalizedAddress = address.trim();
        if (normalizedAddress.isEmpty()) {
            throw new IllegalArgumentException("Адрес не может быть пустым или состоять только из пробелов.");
        }
        if (weight < 1 || weight > 20) {
            throw new IllegalArgumentException("Вес должен быть в диапазоне от 1 до 20 кг включительно.");
        }
        address = normalizedAddress;
    }
}

public class ParcelApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите адрес доставки: ");
            String address = scanner.nextLine();

            System.out.print("Введите вес посылки (1–20 кг): ");
            String weightInput = scanner.nextLine().trim();

            try {
                int weight;
                try {
                    weight = Integer.parseInt(weightInput);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Вес должен быть целым числом.");
                }

                Parcel parcel = new Parcel(address, weight);
                System.out.println("Посылка оформлена: " + parcel);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + " Введите данные заново.");
            }
        }

        scanner.close();
    }
}
