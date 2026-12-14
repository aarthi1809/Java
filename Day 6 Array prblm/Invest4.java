import java.util.Arrays;

public class Invest4 {

    public static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        Arrays.stream(balances).forEach(System.out::println);

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 10000;

        double[] factors = {1.01, 0.99, 1.02};

        computeDailyBalances(initialCapital, factors);
    }
}