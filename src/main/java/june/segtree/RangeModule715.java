package june.segtree;

/**
 *   <<1  是 乘以2
 *   >>1  是 除以2
 */
public class RangeModule715 {

    public static void main(String[] args) {
        RangeModule715 obj = new RangeModule715();
        obj.addRange(10, 20);
        obj.removeRange(14, 16);
        System.out.println(obj.queryRange(10, 14));
        System.out.println(obj.queryRange(13, 15));
        System.out.println(obj.queryRange(16, 17));
    }


    private boolean update[];
    private boolean isValid[];
    int N;

    public RangeModule715() {
        N = (int)Math.pow(10, 5);
        update = new boolean[N<<2];
        isValid = new boolean[N<<2];
    }

    public void pushDown(int rt) {
        if (update[rt]) {
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            isValid[rt<<1] = isValid[rt];
            isValid[rt<<1|1] = isValid[rt];
            update[rt] = false;
        }
    }

    public void pushUp(int rt) {
        isValid[rt] = isValid[rt<<1] && isValid[rt<<1|1];
    }

    public void addRange(int left, int right) {
        update(left, right, 1, N, true,1);
    }

    public void removeRange(int left, int right) {
        update(left, right, 1, N, false, 1);
    }

    //   [L, R)
    private void update(int L, int R, int l, int r, boolean C, int rt) {
        if (L <= l && r < R) {
            isValid[rt] = true;
            return;
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
        if (L <= mid) {
            update(L, R, l, mid, C,rt<<1);
        }
        if (R > mid) {
            update(L, R, mid, r, C, rt<<1|1);
        }
        pushUp(rt);
    }

    public boolean queryRange(int left, int right) {
        return query(left, right, 1, N, 1);
    }

    //   [L, R)
    private boolean query(int L, int R, int l, int r, int rt) {
        if (L <= l && r < R) {
            return isValid[rt];
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
        boolean left = false;
        boolean right = false;
        if (L <= mid) {
            left = query(L, R, l, mid, rt<<1);
        }
        if (R > mid) {
            right = query(L, R, mid, r, rt<<1|1);
        }
        pushUp(rt);
        return (left && right);
    }


}
