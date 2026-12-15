import java.util.Scanner;

public class Task2CourierRoute {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        int[] costs = new int[n];
        for (int i = 0; i < n; i++) {
            costs[i] = scanner.nextInt();
        }
        long energy = scanner.nextLong();

        System.out.println(maxHouses(costs, energy));
        scanner.close();
    }

    public static int maxHouses(int[] costs, long energy) {
        int left = 0;
        long currentSum = 0;
        int maxHouses = 0;

        for (int right = 0; right < costs.length; right++) {
            currentSum += costs[right];

            while (currentSum > energy && left <= right) {
                currentSum -= costs[left];
                left++;
            }

            if (currentSum <= energy) {
                int windowLen = right - left + 1;
                if (windowLen > maxHouses) {
                    maxHouses = windowLen;
                }
            }
        }

        return maxHouses;
    }
}
