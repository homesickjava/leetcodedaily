package lc2025.lc202507;

import java.util.Arrays;

public class Class2410 {

    public static void main(String[] args) {
        int []players = {1,1,1}, trainers = {10};
        System.out.println(matchPlayersAndTrainers(players, trainers));
    }

    public static int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);
        int res = 0;
        int i = 0, j = 0;
        while (i < players.length && j < trainers.length) {
            if (players[i] <= trainers[j]) {
                res++;
                i++;
                j++;
            } else {
                j++;
            }
        }

        return res;
    }
}
