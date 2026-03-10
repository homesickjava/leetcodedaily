package june.segtree;

import java.util.*;

public class FallingSqures699 {

    public static void main(String[] args) {
        int pos[][] = new int[][]{{9,6},{2,2},{2,6}};
        List<Integer> ans = fallingSquares(pos);
        for (int i : ans)
            System.out.println(i);
    }

    public static Map<Integer, Integer> index(int[][] positions) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < positions.length; i++) {
            set.add(positions[i][0]);
            set.add(positions[i][0]+positions[i][1] - 1);
        }
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for (int i : set) {
            map.put(i, ++count);
        }
        return map;
    }

    public static List<Integer> fallingSquares(int[][] positions) {
        SegmentTree seg = new SegmentTree(positions);
        Map<Integer, Integer> map = index(positions);
        int N = map.size();
        int max = 0;
        List<Integer> ans = new ArrayList<Integer>();
        for (int i = 0; i < positions.length; i++) {
            int L = map.get(positions[i][0]);
            int R = map.get(positions[i][0] + positions[i][1] - 1);
            int height = seg.query(L, R, 1, N, 1) + positions[i][1];
            max = Math.max(height, max);
            ans. add(max);
            seg.update(L, R, height,  1, N, 1 );
        }
        return ans;
    }


}

class SegmentTree {
    int arr[];
    int height[];
    int change[];
    int lazy[];
    boolean update[];

    public SegmentTree(int[][] positions) {
        int MAXN = positions.length + 1;
        this.arr = new int[MAXN];
        this.height = new int[MAXN<<2];
        this.change = new int[MAXN<<2];
        this.lazy = new int[MAXN<<2];
        this.update = new boolean[MAXN<<2];
        for (int i = 0; i < positions.length; i++) {
            arr[i+1] = positions[i][1];
        }
    }

    public void pushUp(int rt) {
        height[rt] = Math.max(height[rt<<1],height[rt<<1|1]);
    }

    public void pushDown(int rt) {
        if (update[rt]) {
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            lazy[rt<<1] = 0;
            lazy[rt<<1|1] = 0;
            change[rt<<1] = change[rt];
            change[rt<<1|1] = change[rt];
            height[rt<<1] = change[rt];
            height[rt<<1|1] = change[rt];
            update[rt] = false;
        }
    }

    public void update(int L, int R, int C, int l, int r, int rt) {
        if (L <= l && r <= R) {
            update[rt] = true;
            height[rt] = C;
            change[rt] = C;
            return;
        }
        int mid = (l + r) >> 1;
        pushDown(rt);
        if (L <= mid) {
            update(L, R, C, l, mid, rt<<1);
        }
        if (R > mid) {
            update(L, R, C, mid + 1, r, rt<<1|1);
        }
        pushUp(rt);
    }

    public int query(int L, int R, int l, int r, int rt) {
         int ans = 0;
        if (L <= l && r <= R) {
            ans = Math.max(ans, height[rt]);
            return ans;
        }
        int mid = (l + r) >> 1;
        pushDown(rt);
        int left = 0;
        int right = 0;
        if (L <= mid) {
            left = query(L, R, l, mid, rt<<1);
        }
        if (R > mid) {
            right = query(L, R, mid + 1, r, rt<<1|1);
        }
        pushUp(rt);
        return Math.max(left, right);
    }

}