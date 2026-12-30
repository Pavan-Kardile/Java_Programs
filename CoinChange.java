import java.util.Arrays;

public class CoinChange {
    public static int minimumCoins(int[] coins, int amount) {
        int[] minimum = new int[amount + 1];
        Arrays.fill(minimum, amount + 1);
        minimum[0] = 0;

        for (int value = 1; value <= amount; value++) {
            for (int coin : coins) {
                if (coin <= value) {
                    minimum[value] = Math.min(minimum[value], 1 + minimum[value - coin]);
                }
            }
        }

        return minimum[amount] > amount ? -1 : minimum[amount];
    }

    public static void main(String[] args) {
        System.out.println("Minimum coins: " + minimumCoins(new int[] { 1, 2, 5 }, 11));
    }
}
