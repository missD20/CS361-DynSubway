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
    long tripCounter(int destination, int nSteps) {
          if (nSteps == 1)
            {
              // Base case: We can do this in 1 step if destination is
              // directly connected to 0.
              if (connected[0][destination])
                return 1;
              else
                return 0;
            }
          else
            {
              // General case: We can get to destination in nSteps steps if
              // we can get to station S in (nSteps-1) steps and if S connects
              // to destination.
              long totalTrips = 0;
              for (int S = 0; S < nStations; ++S)
                {
                  if (connected[S][destination])
                    {
                      // Recursive call
                      totalTrips += tripCounter (S, nSteps-1);
                    }
                }
              return totalTrips;
            }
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