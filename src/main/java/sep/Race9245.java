package sep;

public class Race9245 {

    public int unSuitability(int[] operate) {
        int L = 0;
        int R = 0;
        int max = 0;
        int ans = Integer.MAX_VALUE;
        while (L >= 0 && R < operate.length) {
            int sum = 0;
            for (int i = L; i <= R; i++) {
                sum += operate[i];
            }
            max = Math.max(max, sum);
        }
        return -1;
    }


}
