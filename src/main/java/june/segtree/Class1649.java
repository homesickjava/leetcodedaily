package june.segtree;

public class Class1649 {

    public static void main(String[] args) {
        int []nums = new int[]{1,3,3,3,2,4,2,1,2};
        System.out.println(createSortedArray(nums));
    }

    public static int createSortedArray(int[] instructions) {
        SegTree1649 node = new SegTree1649(instructions);
        int N = instructions.length;
        return node.query(1, N, 1, N, 1);
    }
}

class SegTree1649 {
    int arr[];
    int max[];
    int min[];
    int cost[];
    int len;

    public SegTree1649(int nums[]) {
        int N = nums.length;
        arr = new int[N << 2];
        max = new int[N << 2];
        min = new int[N << 2];
        cost = new int[N << 2];
        len = N;
        for (int i = 0; i < nums.length; i++) {
            arr[i+1] = nums[i];
        }
        build(1, N, 1);
    }

    public void build(int L, int R, int rt) {
        if (L == R) {
            max[rt] = arr[L];
            min[rt] = arr[L];
            len = 1;
            return;
        }
        int mid = (L + R) >> 1;
        build(L, mid, rt << 1);
        build(mid+1, R, rt << 1|1);
        pushUp(L, R, rt);
    }

    public void pushUp(int L, int R, int rt) {
        max[rt] = Math.max(max[rt<<1], max[rt<<1|1]);
//        min[rt] = Math.min(min[rt<<1], min[rt<<1|1]);
        cost[rt] = cost[rt<<1] + cost[rt<<1|1];
        int mid = (L + R) >> 1;
        if (max[rt<<1|1] < max[rt<<1]) {
//            //比较前面，所有比该数大的数有多少个
            for (int i = L; i <= mid; i++) {
                for (int j = mid+1; j <= R ; j++) {
                    if (arr[j] < min[rt<<1]) {
                        continue;
                    }
                    if (arr[j] < arr[i]) {
                        cost[rt]++;
                    }
                }
            }
        }
    }

    public int query(int L, int R, int l, int r, int rt) {
        if (L <= l && r <= R) {
            return cost[rt];
        }
        int mid = (l + r) >> 1;
        int ans = 0;
        if (L <= mid) {
            ans += query(L, R, l, mid, rt<<1);
        }
        if (R > mid) {
            ans += query(L, R, mid+1, r, rt<<1|1);
        }
        pushUp(L, R, rt);
        return ans;
    }
}