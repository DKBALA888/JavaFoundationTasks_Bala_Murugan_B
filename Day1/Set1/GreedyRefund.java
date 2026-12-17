package Day1_Set1;

import java.util.Scanner;

public class GreedyRefund {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] coins = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.print("Enter Refund Amount: ");
        int amount = 1200;

        int count = 0;

        for (int i = 0; i < coins.length; i++) {

            while (amount >= coins[i]) {

                amount = amount - coins[i];

                System.out.println(coins[i]);

                count++;
            }
        }

        System.out.println("Total Notes/Coins: " + count);

        sc.close();
    }
}
Output:
