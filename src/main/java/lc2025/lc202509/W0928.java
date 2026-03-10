package lc2025.lc202509;

import com.sun.org.apache.bcel.internal.generic.IF_ACMPEQ;

import java.util.*;

public class W0928 {

    public static void main(String[] args) {
//        int nums[] = new int[]{1,8,16};
//        System.out.println(evenNumberBitwiseORs(nums));
        int nums[] = new int[] {1,36,15,17};
        System.out.println(new W0928().maxTotalValue(nums, 10));
    }

    long ans = 0l;

    public long maxTotalValue(int[] nums, int k) {
        int N = nums.length;
        if (k == 0 || N == 1) return 0;
        if (N == 2) return Math.abs(nums[0] - nums[1]);
        PriorityQueue<int []> pq = new PriorityQueue<>((a, b) -> a[1] == b[1] ? a[0] - b[0] : b[1] - a[1]);
        for (int i = 0; i < N; i++) {
            pq.add(new int[]{i, nums[i]});
        }
        List<int []> list = new ArrayList<>();
        while (!pq.isEmpty()) {
            int []arr = pq.poll();
            list.add(new int[]{arr[0], arr[1]});
        }
        int L = 0, R = N - 1;
        int max[] = list.get(L), min[] = list.get(R);
        int maxV = max[1] - min[1];
        int l = Math.min(max[0], min[0]), r = Math.max(max[0], min[0]);
        int cnt = 1 + // [l, r]子数组本身
                (l - 0) + //子数组左边的元素个数
                (N - 1 - r) + //子数组右边的元素个数
                (l - 0) * (N - 1 - r) ; // 左边个数 * 右边个数
        ans += maxV * Math.min(k , cnt);
        k -= cnt;
        if (k <= 0) return ans;
        if (L < R && k > 0) {
            int nextL[] = list.get(L + 1), nextR[] = list.get(R - 1);
            int cpy[] = new int[N - 1];
            int del = 0;
            if (max[1] - nextR[1] > nextL[1] - min[1]) {
                del = min[0];
            } else {
                del = max[0];
            }
            int cpy1[] = Arrays.copyOfRange(nums, 0, del);
            int cpy2[] = Arrays.copyOfRange(nums, del + 1, N);

            maxTotalValue(cpy, k);
        }
        return ans;
    }

    private static int getL(int L) {
        L++;
        return L;
    }

    class SegmentTreeW0928 {
        int []nums;
        int arr[];
        int max[];
        int min[];

        public SegmentTreeW0928(int[] nums) {
            this.nums = nums;
            arr = new int[nums.length + 1];
            int N = arr.length;
            for (int i = 0; i < N; i++) {
                arr[i + 1] = nums[i];
            }
            max = new int[N << 2];
            min = new int[N << 2];
        }

        public void pushUp(int rt) {
            max[rt] = Math.max(max[rt << 1], max[rt << 1|1]);
            min[rt] = Math.min(min[rt << 1], min[rt << 1|1]);
        }

        public void pushDown(int rt) {
            max[rt << 1] = max[rt];
            max[rt << 1|1] = max[rt];
            min[rt << 1] = min[rt];
            min[rt << 1|1] = min[rt];
        }

        public int query(int rt, int l, int r, int L, int R) {
            int ans = 0;
            if (L <= l && r <= R) {
                ans = Math.max(ans, max[rt]);
                return ans;
            }
            int mid = rt >> 1;
            int left = 0, right = 0;
            pushDown(rt);
            if (L <= mid) {
                left = query(rt, l, mid, L, R);
            }
            if (R <= mid) {
                right = query(rt, mid + 1, R, L, R);
            }
            pushUp(rt);
            return Math.max(left, right);
        }
    }



    public static int minSplitMerge(int[] nums1, int[] nums2) {
        return 0;
    }

    public static long maxTotalValueII(int[] nums, int k) {
        long res = 1l;
        int max = 0, min = Integer.MAX_VALUE;
        for (int v : nums) {
            max = Math.max(max, v);
            min = Math.min(min, v);
        }
        return res * (max - min) * k;
    }

    public static int evenNumberBitwiseORs(int[] nums) {
        int res = 0;
        for (int k : nums) {
            if (k % 2 == 0) {
                res |= k;
            }
        }
        return res;
    }


}
