package june.segtree;

public class IntArrSegTree {
    private int[] arr;
    private int[] sum;
    private int[] lazy;
    private int[] change;
    private boolean[] update;

    public IntArrSegTree(int []ori) {
        int MAXN = ori.length + 1;
        arr = new int[MAXN];
        sum = new int[MAXN<<2];
        lazy = new int[MAXN<<2];
        change = new int[MAXN<<2];
        update = new boolean[MAXN<<2];
        for (int i = 0; i < ori.length; i++) {
            arr[i+1] = ori[i];
        }
    }

    public void build(int l, int r, int rt) {
        if (l == r) {
            sum[rt] = arr[rt];
            return;
        }
        int mid = (l + r) >> 2;
        build(l, mid, rt>>1);
        build(mid+1, r, rt>>1|1);
        pushUp(rt);
    }

    public void pushDown(int rn, int ln, int rt) {
        if (update[rt]) {
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            change[rt<<1] = change[rt];
            change[rt<<1|1] = change[rt];
            lazy[rt<<1] = 0;
            lazy[rt<<1|1] = 0;
            sum[rt<<1] = change[rt]*ln;
            sum[rt<<1|1] = change[rt]*rn;
            update[rt] = false;
        }
        if (lazy[rt]!=0) {
            lazy[rt<<1] += lazy[rt];
            lazy[rt<<1|1] += lazy[rt];
            sum[rt<<1] += lazy[rt]*ln;
            sum[rt<<1|1] += lazy[rt]*rn;
            lazy[rt] = 0;
        }
    }

    public void pushUp(int rt) {
        sum[rt] = sum[rt<<1] + sum[rt<<1|1];
    }

    public void add(int L, int R, int l, int r, int c, int rt) {
        if (L <= l && r <= R) {
            sum[rt] += c * (r - l + 1);
            change[rt] += c;
            return;
        }
        int mid = (l + r)>>1;
        pushDown(rt, mid-l+1, r-mid);
        if (L <= mid) {
            add(L, mid, l, r, c, rt);
        }
        if (R > mid) {
            add(mid+1, R, l, r, c, rt);
        }
        pushUp(rt);
    }

    public void update(int L, int R, int c, int l, int r, int rt) {
        if (L <= l && r <= R) {
            update[rt] = true;
            change[rt] = c;
            sum[rt] = c * (r - l + 1);
            lazy[rt] = 0;
            return;
        }
        int mid = (l + r)>>1;
        pushDown(rt, mid-l+1, r-mid);
        if (L <= mid) {
            update(L, mid, l, r, c, rt);
        }
        if (R > mid) {
            update(mid+1, R, l, r, c, rt);
        }
        pushUp(rt);
    }

    public int query(int L, int R, int l, int r, int c, int rt) {
        if (L <= l && r <= R) {
            return sum[rt];
        }
        int ans = 0;
        int mid = (l + r)>>1;
        pushDown(rt, mid-l+1, r-mid);
        if (L <= mid) {
            ans += query(L, mid, l, r, c, rt);
        }
        if (R > mid) {
            ans +=query(mid+1, R, l, r, c, rt);
        }
        pushUp(rt);
        return ans;
    }
}
