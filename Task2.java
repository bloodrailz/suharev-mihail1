public class Task2 {

    public static int maxHouses(int[] costs, int energy) {
        int left = 0;
        int currentSum = 0;
        int maxLen = 0;
        for (int right = 0; right < costs.length; right++) {
            currentSum += costs[right]; 
            while (currentSum > energy && left <= right) {
                currentSum -= costs[left];
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
    public static void main(String[] args) {
        int[] costs = {4, 2, 1, 5, 1};
        int energy = 7;
        int result = maxHouses(costs, energy);
        System.out.println("Максимальное количество домов: " + result);
    }
}