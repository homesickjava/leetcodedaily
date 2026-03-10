package august.daily;

public class MergeSort327 {

    public static void main(String[] args) {
        MergeSort327 obj = new MergeSort327();
        int nums[] = new int[]{2147483647,-2147483648,-1,0};
        System.out.println(obj.countRangeSum(nums, -1, 0));
    }

    public int countRangeSum(int[] nums, int lower, int upper) {
        long sums[] = new long[nums.length];
        sums[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            sums[i] = sums[i - 1] + nums[i];
        }
        return process(sums, 0, sums.length - 1, lower, upper);
    }

    public int process(long sums[], int L, int R, int lower, int upper) {
        if (L == R) {
            return sums[L] >= lower && sums[L] <= upper ? 1 : 0;
        }
        int M = L + ((R - L) >> 1);
        int leftResult = process(sums, L, M, lower, upper);
        int rightResult = process(sums, M + 1, R, lower, upper);
        int mergeResult = merge(sums, L, M, R, lower, upper);
        return leftResult + rightResult + mergeResult;
    }



    public int merge(long[] arr, int L, int M, int R, int lower, int upper) {
        int ans = 0;
        int winL = L;
        int winR = L;
        for (int i = M + 1; i <= R; i++) {
            long min = arr[i] - upper;
            long max = arr[i] - lower;
            while (winR <= M && arr[winR] <= max) {
                winR++;
            }
            while (winL <= M && arr[winL] < min) {
                winL++;
            }
            ans += winR - winL;
        }
        long[] help = new long[R - L + 1];
        int i = 0;
        int p1 = L;
        int p2 = M + 1;
        while (p1 <= M && p2 <= R) {
            help[i++] = arr[p1] <= arr[p2] ? arr[p1++] : arr[p2++];
        }
        while (p1 <= M) {
            help[i++] = arr[p1++];
        }
        while (p2 <= R) {
            help[i++] = arr[p2++];
        }
        for (i = 0; i < help.length; i++) {
            arr[L + i] = help[i];
        }
        return ans;
    }



}
