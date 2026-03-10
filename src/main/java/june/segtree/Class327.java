package june.segtree;

import java.net.PortUnreachableException;
import java.util.Arrays;

/**
 *   <<1  是 乘以2
 *   >>1  是 除以2
 */
public class Class327 {

    public static void main(String[] args) {
        Class327 obj = new Class327();
        int []nums = new int[]{-2147483647,0,-2147483647,2147483647};
        obj.countRangeSum(nums, -564, 3864);
    }

    public int countRangeSum(int[] nums, int lower, int upper) {
        SegTree327 st = new SegTree327(nums);
        int L = 1;
        int ans = 0;
        while (L < st.N) {
            int R = L;
            long sum = st.arr[L];
            while (R < st.N) {
                if (sum >= lower && sum <= upper) {
                    System.out.println("[" + L + ", " + R + "] = " + sum);
                    ans++;
                }
                sum += st.arr[++R];
            }
            L++;
        }
        return ans;
    }
}

class SegTree327 {

    public int[] arr;
    public long[] sum;
    public int[] change;
    public boolean[] update;
    public int N;

    public SegTree327(int[] nums) {
        N = nums.length + 1;
        arr = new int[N<<2];
        sum = new long[N<<2];
        change = new int[N<<2];
        update = new boolean[N<<2];
        for (int i = 0; i < nums.length; i++) {
            arr[i+1] = nums[i];
        }
        build(1, N, 1);
    }

    public void build(int l, int r, int rt) {
        if (l == r) {
            sum[rt] = arr[l];
            return;
        }
        int mid = (l + r) >> 1;
        build(l, mid, rt<<1);
        build(mid+1, r, rt<<1|1);
        pushUp(rt);
    }

    public void pushDown(int rt) {
        if (update[rt]) {
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            change[rt<<1] = change[rt];
            change[rt<<1|1] = change[rt];
            sum[rt<<1] = change[rt];
            sum[rt<<1|1] = change[rt];
            update[rt] = false;
        }
    }

    public void pushUp(int rt) {
        sum[rt] = sum[rt << 1] + sum[rt << 1 | 1];
    }

    public long query(int L, int R, int l, int r, int rt) {
        if (L <= l && r <= R) {
            return sum[rt];
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
        long left = 0;
        long right = 0;
        if (L <= mid) {
            left += query(L, R, l, mid, rt<<1);
        }
        if (R > mid) {
            right += query(L, R, mid + 1, r, rt<<1|1);
        }
        pushUp(rt);
        return left + right;
    }

}
