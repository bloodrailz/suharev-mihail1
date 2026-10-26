import java.util.Scanner;

public class Task3 {
    public static int getMinBat(int n) {
        int[] capacities = {6, 4, 1};
        int count = 0;
        for (int cap : capacities) {
            if (n == 0) {
                break;
            }
            count += n / cap;
            n %= cap;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            System.out.println(getMinBatteries(n));
        }
        scanner.close();
    }
}