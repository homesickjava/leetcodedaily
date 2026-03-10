package oct;


public class Race10091 {

    public static void main(String[] args) {
        int[][] logs = new int[][]{{0,3},{2,5},{0,9},{1,15}};
        System.out.println(hardestWorker(10, logs));
    }

    public static int hardestWorker(int n, int[][] logs) {
        if (logs == null || logs.length == 0) {
            return 0;
        }
        if (logs.length == 1) {
            return logs[0][0];
        }
        int ans = logs[0][0];
        int max = logs[0][1];
        for (int i = 1; i < logs.length; i++) {
            int id = logs[i][0];
            if (max <= logs[i][1] - logs[i-1][1]) {
                if (max == logs[i][1] - logs[i-1][1]) {
                    ans = Math.min(ans, id);
                } else {
                    ans = id;
                }
                max = Math.max(max, logs[i][1] - logs[i-1][1]);
            }
        }
        return ans;
    }


}
