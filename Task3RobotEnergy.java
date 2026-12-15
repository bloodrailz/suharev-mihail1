import java.util.Arrays;
import java.util.Scanner;

public class Task3RobotEnergy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        System.out.println(minBatteries(n));
        scanner.close();
    }

    public static int minBatteries(int n) {
        int[] denominations = {6, 4, 1};
        int inf = n + 1;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int d : denominations) {
                if (i >= d && dp[i - d] + 1 < dp[i]) {
                    dp[i] = dp[i - d] + 1;
                }
            }
        }

        return dp[n] == inf ? -1 : dp[n];
    }
}
