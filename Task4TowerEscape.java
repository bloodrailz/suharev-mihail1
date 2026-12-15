import java.util.Scanner;

public class Task4TowerEscape {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        System.out.println(countWays(n, false));
        scanner.close();
    }

    public static int countWays(int remainingSteps, boolean lastJumpWasTwo) {
        if (remainingSteps < 0) {
            return 0;
        }
        if (remainingSteps == 0) {
            return 1;
        }

        int totalWays = countWays(remainingSteps - 1, false);

        if (!lastJumpWasTwo) {
            totalWays += countWays(remainingSteps - 2, true);
        }

        return totalWays;
    }
}
