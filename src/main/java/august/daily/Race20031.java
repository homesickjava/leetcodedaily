package august.daily;


import java.util.*;

public class Race20031 {



    public static class SegmentTree {
        private int[] change;
        private boolean[] update;

        public SegmentTree(int [][]shift) {
            Set<Integer> set = new TreeSet<>();
            for (int i = 0; i < shift.length; i++) {
                set.add(shift[i][0]);
                set.add(shift[i][1]);
            }
            Map<Integer, Integer> map = new HashMap<>();
            int index = 1;
            for (int k : set) {
                map.put(k, index++);
            }
            int N = index;
            change = new int[N << 2];
            update = new boolean[N << 2];
            for (int i = 0; i < shift.length; i++) {
                update(map.get(shift[i][0]), map.get(shift[i][1]), shift[i][2], 1, N, 1);
            }
        }

        private void pushUp(int rt) {

        }

        // ln表示左子树元素结点个数，rn表示右子树结点个数
        private void pushDown(int rt, int ln, int rn) {
            if (update[rt]) {
                update[rt << 1] = true;
                update[rt << 1 | 1] = true;
                change[rt << 1] = change[rt];
                change[rt << 1 | 1] = change[rt];
                update[rt] = false;
            }
        }

        public void update(int L, int R, int C, int l, int r, int rt) {
            if (L <= l && r <= R) {
                update[rt] = true;
                change[rt] = C;
                return;
            }
            int mid = (l + r) >> 1;
//            pushDown(rt, mid - l + 1, r - mid);
            if (L <= mid) {
                update(L, R, C, l, mid, rt << 1);
            }
            if (R > mid) {
                update(L, R, C, mid + 1, r, rt << 1 | 1);
            }
            pushUp(rt);
        }

        public int query(int L, int R, int l, int r, int rt) {
            if (L <= l && r <= R) {

            }
            int mid = (l + r) >> 1;
            pushDown(rt, mid - l + 1, r - mid);
            int left = 0;
            int right = 0;
            if (L <= mid) {
                left = query(L, R, l, mid, rt << 1);
            }
            if (R > mid) {
                right = query(L, R, mid + 1, r, rt << 1 | 1);
            }
            return Math.max(left, right);
        }

    }
}


