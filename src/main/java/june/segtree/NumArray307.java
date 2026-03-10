package june.segtree;

/**
 *   <<1  是 乘以2
 *   >>1  是 除以2
 */
public class NumArray307 {

    public static void main(String[] args) {
        int num[] = new int[]{9, -8};
        NumArray307 obj = new NumArray307(num);
        obj.update(0,3);
        System.out.println(obj.sumRange(1,1));
        System.out.println(obj.sumRange(0,1));
        obj.update(1,-3);
        System.out.println(obj.sumRange(0,1));
    }

    private int[] arr;
    private int[] sum;
    private int[] change;
    private int N ;
    private boolean[] update;

    public NumArray307(int []nums) {
        N = nums.length + 1;
        arr = new int[N<<2];
        sum = new int[N<<2];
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
        build(mid + 1, r, rt<<1|1);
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
        sum[rt] = sum[rt<<1] + sum[rt<<1|1];
    }

    public void update(int index, int val) {
        update(index + 1, index + 1, 1, N, val, 1);
    }

    private void update(int L, int R, int l, int r, int C, int rt) {
        if (L <= l  && r <= R) {
            update[rt] = true;
            change[rt] = C;
            sum[rt] = C;
            return;
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
        if (L <= mid) {
            update(L, R, l, mid, C, rt<<1);
        }
        if (R > mid) {
            update(L, R, mid + 1, r, C, rt<<1|1);
        }
        pushUp(rt);
    }

    public int sumRange(int left, int right) {
        int L = left + 1;
        int R = right + 1;
        return query(L, R, 1, N, 1);
    }

    private int query(int L, int R, int l, int r, int rt) {
        if (L <= l && r <= R) {
            return sum[rt];
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
        int ans = 0;
        if (L <= mid) {
            ans += query(L, R, l, mid, rt<<1);
        }
        if (R > mid) {
            ans += query(L, R, mid + 1, r, rt<<1|1);
        }
        pushUp(rt);
        return ans;
    }
}
