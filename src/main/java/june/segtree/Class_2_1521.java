package june.segtree;

public class Class_2_1521 {

    public static void main(String[] args) {
        Class_2_1521 obj = new Class_2_1521();
        int nums[] = new int[]{32770,65535,32769};
        System.out.println(obj.closestToTarget(nums, 32768));
    }

    public int closestToTarget(int[] nums, int target) {
        SegNode1521 node = new SegNode1521(nums);
        int minTarget = Integer.MAX_VALUE;
        int L = 1;
        int R = L;
        int N = nums.length;
        while (L <= N && R <= N) {
            int min = node.query(L, R, 1, N, 1);
            minTarget = Math.min(minTarget, Math.abs(min - target));
            if (minTarget == 0) {
                return minTarget;
            }
            if (min < target) {
                while (min < target) {
                    L++;
                    R=Math.max(L, R);
                    min = node.query(L, R, 1, N, 1);
                    minTarget = Math.min(minTarget, Math.abs(min - target));
                }
            } else {
                if (R < N)
                    R++;
                else {
                    L++;
                    R=L;
                }
            }
        }
        return minTarget;
    }

}

class SegNode1521 {
    int []arr;
    int and[];

    public SegNode1521(int nums[]) {
        int N = nums.length;
        arr = new int[N<<2];
        and = new int[N<<2];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.MAX_VALUE;
            and[i] = Integer.MAX_VALUE;
        }
        for (int i = 0; i < nums.length; i++) {
            arr[i+1] = nums[i];
        }
        build(1, N, 1);
    }

    public void build(int L, int R, int rt) {
        if (L == R) {
            and[rt] = arr[L];
            return;
        }
        int mid = (L + R) >> 1;
        if (L <= mid) {
            build(L, mid, rt<<1);
        }
        if (R > mid) {
            build(mid+1, R, rt<<1|1);
        }
        and[rt] = and[rt<<1] & and[rt<<1|1];
    }

    public int query(int L, int R, int l, int r, int rt) {
        if (r < L || l > R) {
            return Integer.MAX_VALUE;
        }
        if (L <= l && r <= R) {
            return and[rt];
        }
        int mid = (l + r) >> 1;
        int ans = Integer.MAX_VALUE;
        if (L <= mid)
            ans = ans & query(L, R, l, mid, rt<<1);
        if (R > mid)
            ans = ans & query(L, R, mid+1, r, rt<<1|1);
        pushUp(rt);
        return ans;
    }

    public void pushUp(int rt) {
        and[rt] = and[rt<<1] & and[rt<<1|1];
    }
}