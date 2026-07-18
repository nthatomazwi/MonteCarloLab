
// Nthato's first Monte Carlo Simulator

import java.util.Random;

public class MonteCarloLab {

    public static void main(String[] args) {

        Random random = new Random();

        double money = 100000;

        String[] stocks = {
                "Apple",
                "Microsoft",
                "Amazon",
                "Nvidia",
                "Nike",
                "Adidas"
        };

        // Average yearly return (%)
        double[] averageReturn = {
                12,
                10,
                11,
                18,
                8,
                9
        };

        // Risk (%)
        double[] risk = {
                15,
                12,
                14,
                30,
                18,
                20
        };

        System.out.println("=================================");
        System.out.println("      MONTE CARLO SIMULATOR");
        System.out.println("=================================");

        System.out.printf("Starting Investment: R%.2f%n%n", money);

        for (int i = 0; i < stocks.length; i++) {

            // Generate one random yearly return
            double randomReturn = averageReturn[i] + (random.nextDouble() * 2 - 1) * risk[i];

            double finalValue = money * (1 + randomReturn / 100);

            System.out.println(stocks[i]);
            System.out.println("------------------------");
            System.out.printf("Expected Return : %.1f%%%n", averageReturn[i]);
            System.out.printf("Risk            : %.1f%%%n", risk[i]);
            System.out.printf("Simulated Return: %.2f%%%n", randomReturn);
            System.out.printf("Portfolio Value : R%.2f%n", finalValue);

            if(finalValue > money)
                System.out.println("Result: PROFIT");

            else
                System.out.println("Result: LOSS");

            System.out.println();
        }

    }

}