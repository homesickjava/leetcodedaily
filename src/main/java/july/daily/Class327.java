package july.daily;

public class Class327 {

    public static void main(String[] args) {
        Class327 obj = new Class327();
        int nums[] = new int[]{-2,5,-1};
        System.out.println(obj.countRangeSum(nums, -2, 2));
    }

    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long sum[] = new long[n];
        for (int i = 0; i < n; i++) {
            sum[i] += nums[i];
        }
        return merge(sum, 0, n, lower, upper);
    }

    public int merge(long sums[], int L, int R, int lower, int upper) {
        if (L == R ) {
            if (sums[L] >= lower && sums[L] <= upper) {
                return 1;
            } else {
                return 0;
            }
        }
        int mid = (L + R) >> 1;
        int leftcount = merge(sums, L, mid, lower, upper);
        int rightcount = merge(sums, mid + 1, R, lower, upper);
        int merge = merge(sums, L, mid, R, lower, upper);
        return leftcount + rightcount + merge;
    }

    public static int merge(long[] arr, int L, int mid, int R, int lower, int upper) {
        int ans = 0;
        int windowL = L;
        int windowR = L;
        for (int i = mid + 1; i <= R; i++) {
            long min = arr[i] - upper;
            long max = arr[i] - lower;
            while (windowR <= mid && arr[windowR] <= max) {
                windowR++;
            }
            while (windowL <= mid && arr[windowL] <= mid) {
                windowL++;
            }
            ans += Math.max(0, windowR - windowL);
        }
        long []help = new long[R - L + 1];
        int i = 0;
        int p1 = L;
        int p2 = mid + 1;
        while (p1 <= mid && p2 <= R) {
            help[i++] = arr[p1] <= arr[p2] ? arr[p1++] : arr[p2++];
        }
        while (p1 <= mid) {
            help[i++] = arr[p1++];
        }
        while (p2 <= R) {
            help[i++] = arr[p2++];
        }
        for (int j = 0; j < help.length; j++) {
            arr[L + j] = help[j];
        }
        return ans;
    }

}

