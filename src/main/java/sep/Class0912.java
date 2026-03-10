package sep;

import java.util.Collections;

public class Class0912 {
    int cow[][] = new int[3][3];

    public Class0912() {
        System.out.println("Press run code to see this in the console!");
        // You can initiate and calculate things here
    }

    /**
     * Task 1: Return the number of cows hiding in corners.
     */

    public int getNumberOfCowsInCorners() {
        // Write your code here

        return -1;
    }

    /**
     * Task 2: Return the number of cows with neighbours.C
     */
    public int getNumberOfCowsWithNeighbours() {
        // Write your code here
        return process(cow, 0, 0);
    }

    int ans = 0;
    public int process(int [][]cow, int i, int j) {
        if (i < cow.length && j < cow[0].length && cow[i][j] == 1) {
            return 1;
        }
        ans += process(cow, i + 1, j);
        ans += process(cow, i, j + 1);
        for (int k = 0; k < cow.length; k++) {
            for (int l = 0; l < cow[0].length; l++) {
                if (cow[k][l] == 1) {
                    if (k+1 < cow.length && cow[k+1][l] == 1) {
                        ans++;
                    }
                    if (k-1 > 0 && cow[k-1][l] == 1) {
                        ans++;
                    }
                    if (l+1 < cow[0].length && cow[k][l+1] == 1) {
                        ans++;
                    }
                    if (l-1 > 0 && cow[k][l-1] == 1) {
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
}
