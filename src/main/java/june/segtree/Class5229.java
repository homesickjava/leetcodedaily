package june.segtree;

public class Class5229 {

    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < nums1.length; i++) {
            sum1 += nums1[i];
            sum2 += nums2[i];
        }
        int []bigger = sum1>=sum2?nums1:nums2;
        int []smaller = bigger==nums1?nums2:nums1;
        return 0;
    }

    public int process(int[] bigger, int[] smaller, int L, int R, boolean change) {
        if (R == bigger.length - 1) {
            int sumb = sum(bigger);
            int sums = sum(smaller);
            return Math.max(sumb, sums);
        }
        if (change) {
            int temp = bigger[L];
            bigger[L] = smaller[L];
            smaller[L] = bigger[L];
        }
        R = L+1;
        return Math.max(process(bigger, smaller,L, R, true),
                process(bigger, smaller,L, R, false));
    }

    public int sum(int num[]) {
        int ans = 0;
        for (int i = 0; i < num.length; i++) {
            ans += num[i];
        }
        return ans;
    }
}
