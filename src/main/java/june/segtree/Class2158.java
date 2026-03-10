package june.segtree;

public class Class2158 {

    public static void main(String[] args) {
        Class2158 obj = new Class2158();
        int [][]paint = new int[][]{{1,4},{4,7},{5,8}};
        obj.amountPainted(paint);
    }

    public int[] amountPainted(int[][] paint) {
        SegTree2158 obj = new SegTree2158(paint);
        int ans[] = new int[paint.length];
        for (int i = 0; i < paint.length; i++) {
            int L = paint[i][0];
            int R = paint[i][1];
            int len = obj.query(L, R, 1, obj.N-1, 1);
            ans[i] = len;
            obj.update(L, R, 1, obj.N-1, 1);
            System.out.println(ans[i]);
        }
        return ans;
    }
}

class SegTree2158 {
    int newarr[];
    int len[];
    int painedlen[];
    boolean update[];
    boolean pained[];
    int N;

    public SegTree2158(int[][] paint) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < paint.length; i++) {
            for (int j = 0; j <= 1; j++) {
                min = Math.min(min, paint[i][j]);
                max = Math.max(max, paint[i][j]);
            }
        }
        newarr = new int[max+1];
        for (int i = 0; i < newarr.length; i++) {
            newarr[i] = i;
        }
        N = newarr.length;
        len = new int[N << 2];
        painedlen = new int[N << 2];
        update = new boolean[N << 2];
        pained = new boolean[N << 2];
        build(1, N-1, 1);
    }

    public void build(int l, int r, int rt) {
        if (l == r) {
            len[rt] = r - l;
            return;
        }
        int mid = (l + r) >> 1;
        build(l, mid, rt<<1);
        build(mid+1, r, rt<<1|1);
        pushUp(l, r, rt);
    }

    public void pushUp(int l, int r, int rt) {
        len[rt] = len[rt<<1] + len[rt<<1|1];
//        len[rt] = r - l;
    }

    public void pushDown(int rt) {
        if (update[rt]) {
            len[rt<<1] = len[rt];
            len[rt<<1|1] = len[rt];
            painedlen[rt<<1] = painedlen[rt];
            painedlen[rt<<1|1] = painedlen[rt];
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            pained[rt<<1] = pained[rt];
            pained[rt<<1|1] = pained[rt];
            update[rt] = false;
        }
    }

    public int update(int L, int R, int l, int r, int rt) {
        if (L <= l && r <= R) {
            update[rt] = true;
            pained[rt] = true;
            //更新L 和 R 的值
//            L = r;
            painedlen[rt] = (r - l) ;
            len[rt] = len[rt] - painedlen[rt];
            return len[rt];
        }
        int mid = (l + r) >> 1;
        int ans = 0;
        if (L <= mid)
            ans += update(L, R, l, mid, rt<<1);
        if (R > mid)
            ans += update(L, R, mid+1, r, rt<<1|1);
        pushUp(l, r, rt);
        return ans;
    }

    public int query(int L, int R, int l, int r, int rt) {
        if (L <= l && r <= R){
            return len[rt];
        }
        int mid = (l + r) >> 1;
        int ans = 0;
        if (L <= mid)
            ans += query(L, R, l, mid, rt<<1);
        if (R > mid)
            ans += query(L, R, mid+1, r, rt<<1|1);
        pushUp(l, r, rt);
        return ans;
    }
}