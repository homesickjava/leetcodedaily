package sep;

import java.util.HashMap;
import java.util.Map;

public class Race9172 {

    public static void main(String[] args) {
        int []pl = new int[]{4,4};
        int []tr = new int[]{2,4,2,2,3,2,4,2,2,3,2,2,1,1,3,3,1,3,2,3,1,3,3,4,1,2,1,2,3,2,3,4,2,2,3,1,3,4,3,3,4,3,2,2,2,1,4,2,4,4,3,1,1,4,2,1,1,4,2,2,3,4,1,1,1,4,4,1,1,4,4,4,2,3,1,1,3,2,1,2,1,1,3,4,4,2,1,4,2,3,1,3,3,4,1,4,1,4,4,1};
        System.out.println(matchPlayersAndTrainers(pl, tr));
    }

    public static int matchPlayersAndTrainers(int[] players, int[] trainers) {
        if (players == null || players.length == 0 || trainers == null || trainers.length == 0) {
            return -1;
        }
        Map<Integer, Integer> trainmap = new HashMap<>();
        Map<Integer, Integer> playmap = new HashMap<>();
        int min = Integer.MAX_VALUE;
        int count = 0;
        for (int i = 0; i < trainers.length; i++) {
            int train = trainers[i];
            boolean f = false;
            for (int j = 0; j < players.length; j++) {
                if (players[j] > train) {
                    f = true;
                    break;
                }
            }
            if (!f) {
                count++;
            }
        }
        min = Math.min(min, count);
        count = 0;
        for (int j = 0; j < players.length; j++) {
            int p = players[j];
            boolean f = false;
            for (int i = 0; i < trainers.length; i++) {
                if (p > trainers[i]) {
                    f = true;
                    break;
                }
            }
            if (!f) {
                count++;
            }
        }
        min = Math.min(min, count);
        return min;
    }



}
