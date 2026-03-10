package lc202404.window;

public class Class2134 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,1,1,0,0,1,0,1,1,0};
        System.out.println(minSwaps(nums));
    }

    public static int minSwaps(int[] nums) {
        int N = nums.length;
        int ones = 0;
        for (int i = 0; i < N; i++) {
            if (nums[i] == 1) {
                ones++;
            }
        }
        int l = 0, r = l, min = N;
        int cnt = 0;
        while (l <= r && r < N * 2) {
            while (r < l + ones) {
                if (nums[r%N] == 0) {
                    cnt++;
                }
                r++;
            }
            min = Math.min(min, cnt);
            cnt -= (nums[l % N] ^ 1);
            l++;
        }
        return min;
    }



}
