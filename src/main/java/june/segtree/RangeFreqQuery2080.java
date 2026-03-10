package june.segtree;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;

public class RangeFreqQuery2080 {

    public static void main(String[] args) {
        int[] nums = new int[]{12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56};
        RangeFreqQuery2080 obj = new RangeFreqQuery2080(nums);
        System.out.println(obj.query(1,2,4));
        System.out.println(obj.query(0,11,33));
    }

    int arr[];
    int newarr[];
    Map<Integer, Integer> map[];
    int N;

    public RangeFreqQuery2080(int[] nums) {
        N = nums.length;
        arr = new int[N << 2];
        newarr = new int[N << 2];
        map = new Map[N << 2];
        for (int i = 0; i < nums.length; i++) {
            arr[i + 1] = nums[i];
        }
        build(1, N, 1);
    }

    public void build(int l, int r, int rt) {
        if (l == r) {
            newarr[rt] = arr[l];
            HashMap<Integer, Integer> obj = new HashMap<>();
            obj.put(newarr[rt], 1);
            map[rt] = obj;
            return;
        }
        int mid = (l + r) >> 1;
        build(l, mid, rt<<1);
        build(mid+1, r, rt<<1|1);
        pushUp(rt);
    }

    public void pushUp(int rt) {
        Map<Integer, Integer> leftmap = map[rt<<1];
        Map<Integer, Integer> rightmap = map[rt<<1|1];
        Map<Integer, Integer> obj = new HashMap<>();
        for (int k : leftmap.keySet()) {
            if (obj.containsKey(k)) {
                obj.put(k, obj.get(k) + leftmap.get(k));
            } else {
                obj.put(k, leftmap.get(k));
            }
        }
        for (int k : rightmap.keySet()) {
            if (obj.containsKey(k)) {
                obj.put(k, obj.get(k) + rightmap.get(k));
            } else {
                obj.put(k, rightmap.get(k));
            }
        }
        map[rt] = obj;
    }

    public int query(int left, int right, int value) {
        return query(left+1, right+1, 1, N, 1, value);
    }

    private int query(int L, int R, int l, int r, int rt, int value) {
        if (L <= l && r <= R) {
            Map<Integer, Integer> obj = map[rt];
            return obj.get(value)==null?0:obj.get(value);
        }
        int mid = (l + r) >> 1;
        int ans = 0;
        if (L <= mid) {
            ans += query(L, R, l, mid, rt<<1, value);
        }
        if (R > mid) {
            ans += query(L, R, mid+1, r, rt<<1|1, value);
        }
        return ans;
    }
}
