package edu.odu.cs.cs361;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Subway {

    private boolean[][] connected; // 2D array, connected[i][j] is true iff stations i
                                   // and j are connected by a direct line.
    private int nStations;

    Subway(int N) {
        nStations = N;
        connected = new boolean[N][N];
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < N; ++j)
                connected[i][j] = false;
        }
    }

    /**
     * Count the number of ways we can go from station 0 to station destination
     * traversing exactly nSteps edges.
     */

//
    long tripCounter(int destination, int nSteps) {
        // The size is (nSteps + 1) to include step 0, and (nStations) for stations 0 to N-1.
        // The result can be large so it is better to use the 'long' type
        long[][] dp = new long[nSteps + 1][nStations];

        // 1. Initialization (Step t=0)
        // If we do nothing we can be at station 0 in 0 steps.
        dp[0][0] = 1;
        // All other stations are inaccessible in 0 steps.

        // 2. Filling the PD matrix from t=1 to nSteps
        for (int t = 1; t <= nSteps; ++t) {
            for (int j = 0; j < nStations; ++j) {
                // dp[t][j] represents the number of paths of length t ending at station j... I think

                // To get to station 'j' in t step, we must come from a neighbor 'i' which was reachable in (t-1) step.
                long totalTripsTo_j = 0;

                // We iterate over all stations 'i'
                for (int i = 0; i < nStations; ++i) {

                    // Condition 1: If i is directly connected with j
                    if (connected[i][j]) {
                        // Condition 2: We add the number of paths that arrived at 'i' in (t-1) steps.
                        totalTripsTo_j += dp[t - 1][i];
                    }
                }
                // Finally, we return the number of paths that end at the destination
                dp[t][j] = totalTripsTo_j;
            }
        }

        //  3. Résultat Final
        return dp[nSteps][destination];
    }

    // Read the subway description and
    // print the number of possible trips.
    private static void solve(BufferedReader input) {
        Scanner in = new Scanner(input);
        int N = in.nextInt();
        int k = in.nextInt();
        Subway subway = new Subway(N);
        while (in.hasNextInt()) {
            int station1 = in.nextInt();
            int station2 = in.nextInt();
            subway.connected[station1][station2] = true;
            subway.connected[station2][station1] = true;
        }
        in.close();
        System.out.println("" + subway.tripCounter(0, k));
    }

    public static void main(String[] args) throws IOException {
        BufferedReader in;
        if (args.length > 0) {
            in = new BufferedReader(new FileReader(args[0]));
        } else {
            in = new BufferedReader(new InputStreamReader(System.in));
        }
        solve(in);
        in.close();
    }
}