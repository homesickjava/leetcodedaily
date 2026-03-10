package nov.weekly;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Class11064 {


    public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
        int R = robot.size();
        int N = factory.length;
        int K = factory[0].length;
        int[][][] dp = new int[R][N][K];
        long ans = 0l;
        long sum = 0;
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < N; j++) {
                int k = 0;
                if (k < factory[j][1]) {
                    dp[i][j][k++] = Math.abs(robot.get(i) - factory[i][0]);
                    ans = Math.min(ans, dp[i][j][k]);
                }
            }
            sum += ans;
        }
        return sum;
    }

    public long minimumTotalDistance2(List<Integer> robot, int[][] factory) {

        long ans = 0l;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < robot.size(); i++) {
            int r = robot.get(i);
            int count = 0;
            for (int j = 0; j < factory.length; j++) {
                int f = factory[j][0];
                int max = factory[j][1];
                if (count < max) {

                }
            }
        }
        return 0l;

    }

}
