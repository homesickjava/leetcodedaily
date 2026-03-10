package june.segtree;

import java.util.*;

/**
 * 第一步，先写线段树的模板
 */
public class FallingSqures699New {

    public static void main(String[] args) {
        int pos[][] = new int[][]{{9,6},{2,2},{2,6}};
        List<Integer> ans = fallingSquares(pos);
        for (int i : ans)
            System.out.println(i);
    }

    public static Map<Integer, Integer> index(int[][] positions) {
        TreeSet<Integer> set = new TreeSet<>();
        //把所有矩形的x位置进行归一化
        //矩形起点：positions[i][0]
        //矩形终点：positions[i][0] + positions[i][1] - 1
        //矩形起点和终点加入顺序set，进行归一化
        for (int i = 0; i < positions.length; i++) {
            set.add(positions[i][0]);
            set.add(positions[i][0] + positions[i][1] - 1);
        }
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for (int i : set) {
            //由于i是set的第1个元素，不是第0个元素，所以count从1开始对set进行归一化
            //所以是++count而不是count++，这一点要注意
            //(PS，计算机中计数的场景才有可能以0开头)
            map.put(i, ++count);
        }
        return map;
    }

    public static List<Integer> fallingSquares(int[][] positions) {
        Map<Integer, Integer> map = index(positions);
        int N = map.size() + 1;
        SegmentTree699 st = new SegmentTree699(N);
        int max = 0;
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < positions.length; i++) {
            int L = map.get(positions[i][0]);
            int R = map.get(positions[i][0] + positions[i][1] - 1);
            int height = st.query(L, R, 1, N, 1) + positions[i][1];
            max = Math.max(max, height);
            res.add(max);
            st.update(L, R, 1, N, height, 1);
        }
        return res;
    }
}

class SegmentTree699{

    private int arr[];
    private int height[];
    private int change[];
    private boolean update[];

    //不需要初始化
    public SegmentTree699(int MAXN) {
        arr = new int[MAXN<<2];
        height = new int[MAXN<<2];
        change = new int[MAXN<<2];
        update = new boolean[MAXN<<2];
    }

    public void pushDown(int rt) {
        if (update[rt]) {
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            change[rt<<1] = change[rt];
            change[rt<<1|1] = change[rt];
            height[rt<<1] = change[rt];
            height[rt<<1|1] = change[rt];
            update[rt] = false;
        }
    }

    public void pushUp(int rt) {
        height[rt] = Math.max(height[rt<<1], height[rt<<1|1]);
    }

    public void update(int L, int R, int l, int r, int C, int rt) {
        if (L <= l && r <= R) {
            update[rt] = true;
            change[rt] = C;
            height[rt] = C;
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

    public int query(int L, int R, int l, int r,int rt) {
        if (L <= l && r <= R) {
            return height[rt];
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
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