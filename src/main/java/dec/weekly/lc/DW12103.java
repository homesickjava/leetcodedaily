package dec.weekly.lc;

public class DW12103 {

    public static void main(String[] args) {
        int[] stones = new int[]{0,3};
        System.out.println(maxJump(stones));
    }

    public static int maxJump2(int[] stones) {
        int n = stones.length;
        int len = 2 * n - 1;
        int arr[] = new int[len];
        int dp[] = new int[len];
        int k = 1;
        for (int j = 0; j < len; j++) {
            if (j < n)
                arr[j] = stones[j];
            else {
                arr[j] = stones[n - 1 - k];
                ++k;
            }
        }
        int min = Integer.MAX_VALUE;
        int preStone = arr[0];
        long status = 0;
        int max = 0;
        for (int j = 1; j < len; j++) {
            if (j < n) {
                max = Math.max(max, Math.abs(arr[j] - preStone));
                preStone = arr[j];
                status = status | (1 << arr[j]);
                for (int q = j + 1; q < len; q++) {
                    max = Math.max(max, Math.abs(arr[j] - preStone));
                    preStone = arr[j];
                    status = status | (1 << arr[j]);
                }
            } else {
                if ((status & (1 << arr[j])) == 0 ) {
                    max = Math.max(max, Math.abs(arr[j] - preStone));
                    preStone = arr[j];
                    status = status | (1 << arr[j]);
                }
            }
        }
        min = Math.min(min, max);
        return min;
    }

    public static int maxJump(int[] stones) {
        int max = stones[1] - stones[0];
        for (int j = 2; j < stones.length; j++) {
            max = Math.max(max, stones[j] - stones[j - 2]);
        }
        return max;
    }

}
