package june.segtree;

public class MajorityChecker {


    public int query(int left, int right, int threshold) {
        int ans = 0;
        int L = left + 1;
        int R = right + 1;
        int key = getAbsoluteSuper(L, R, arr);
        if (key == -1) {
            return -1;
        }
        build(L, R, 1, key);
        ans = query(L, R, 1, N, 1, key);
        //重置times[]为0
        reset(L, R, 1);
        if (ans >= threshold) {
            return key;
        }
        return -1;
    }

    public int N;
    int []arr;
    int times[];
    public MajorityChecker(int[] nums) {
        N = nums.length + 1;
        arr = new int[N<<2];
        times = new int[N<<2];
        for (int i = 0; i < nums.length; i++) {
            arr[i + 1] = nums[i];
        }
    }

    public int getAbsoluteSuper(int left, int right, int[] nums) {
        int candidate = -1;
        int vote = 0;
        int len = Math.min(right, nums.length);
        for (int i = left; i <= len; i++) {
            if (vote == 0) {
                candidate = nums[i];
            }
            if (candidate == nums[i]) {
                vote++;
            } else {
                vote--;
            }
        }
        if (vote > 0) {
            return candidate;
        } else {
            return -1;
        }
    }

    public void build(int l , int r, int rt, int key) {
        if (l == r) {
            times[rt] = arr[l] == key ? 1 : 0;
            return;
        }
        int mid = (l + r) >> 1;
        build(l, mid, rt << 1, key);
        build(mid+1, r, rt<<1|1, key);
        pushUp(rt);
    }

    public void reset(int l , int r, int rt) {
        if (l == r) {
            times[rt] = 0;
            return;
        }
        int mid = (l + r) >> 1;
        reset(l, mid, rt << 1);
        reset(mid+1, r, rt<<1|1);
        pushUp(rt);
    }

    public void pushUp(int rt) {
        times[rt] = times[rt << 1] + times[rt << 1 | 1];
    }

    public int query(int L, int R, int l, int r, int rt, int key) {
        if (L <= l && r <= R) {
            return times[rt];
        }
        int mid = (l + r) >> 1;
        int ans = 0;
        if (L <= mid) {
            ans += query(L, R, l, mid, rt<<1, key);
        }
        if (R > mid) {
            ans += query(L, R, mid + 1, r, rt<<1|1, key);
        }
        pushUp(rt);
        return ans;
    }
}