package dsa;

import java.util.ArrayList;
import java.util.Collections;

public class Knapsack {

    public static int solve(
            int W,
            int wt[],
            int val[],
            int n) {

        int dp[][] =
                new int[n+1][W+1];

        for(int i=0;i<=n;i++) {

            for(int w=0;w<=W;w++) {

                if(i==0 || w==0)
                    dp[i][w]=0;

                else if(
                        wt[i-1] <= w)

                    dp[i][w] =
                            Math.max(

                                    val[i-1]
                                            +
                                            dp[i-1]
                                                    [w-wt[i-1]],

                                    dp[i-1][w]);

                else

                    dp[i][w]
                            =
                            dp[i-1][w];
            }
        }

        return dp[n][W];
    }public static void printSelectedResources(
            int W,
            int wt[],
            int val[],
            String names[],
            int n) {

        int K[][] = new int[n+1][W+1];

        for(int i=0;i<=n;i++) {

            for(int w=0;w<=W;w++) {

                if(i==0 || w==0)
                    K[i][w] = 0;

                else if(wt[i-1] <= w)

                    K[i][w] = Math.max(
                            val[i-1]
                            +
                            K[i-1][w-wt[i-1]],
                            K[i-1][w]);

                else

                    K[i][w] =
                            K[i-1][w];
            }
        }

        System.out.println(
                "\n===== RESOURCE ALLOCATION REPORT =====");

        int res = K[n][W];
        int w = W;

        int totalCost = 0;

        ArrayList<String> selected =
                new ArrayList<>();

        for(int i=n;
            i>0 && res>0;
            i--) {

            if(res == K[i-1][w])
                continue;

            selected.add(
                    names[i-1]
                    + " (Cost: "
                    + wt[i-1]
                    + ", Benefit: "
                    + val[i-1]
                    + ")");

            totalCost += wt[i-1];

            res -= val[i-1];
            w -= wt[i-1];
        }

        Collections.reverse(selected);

        System.out.println(
                "\nAllocated Resources:");

        for(String s : selected) {

            System.out.println(
                    "- " + s);
        }

        System.out.println(
                "\nBudget Provided : "
                + W);

        System.out.println(
                "Budget Used     : "
                + totalCost);

        System.out.println(
                "Budget Left     : "
                + (W-totalCost));

        System.out.println(
                "\nMaximum Benefit : "
                + K[n][W]);
    }
}