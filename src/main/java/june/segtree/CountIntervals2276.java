package june.segtree;

public class CountIntervals2276 {

    CountIntervals2276 left;
    CountIntervals2276 right;
    int l, r;
    int nums;
    CountIntervals2276[] tree;

    public CountIntervals2276(int l, int r) {
        this.l = l;
        this.r = r;
        nums = r - l + 1;
    }

    public void add(int left, int right) {
        add(left, right, 1);
    }

    public CountIntervals2276 add(int left, int right, int rt) {
        if (left <= l && r <= right) {
            CountIntervals2276 obj = new CountIntervals2276(left, right);
            return obj;
        }
        int mid = (left + right) >> 1;
        if (left <= mid) this.left = add(left, mid, rt<<1);
        if (right > mid) this.right = add(mid+1, right, rt<<1|1);
        pushUp(rt);
        return null;
    }

    public void pushUp(int rt) {
//        tree[rt].nums = tree[rt<<1].nums + tree[rt<<1|1].nums;
//        tree[rt].l = tree[rt<<1].l;
//        tree[rt].r = tree[rt<<1|1].r;
        this.nums = left.nums + right.nums;
        this.l = left.l;
        this.r = right.r;
    }

    public int count() {
//        return tree[1].nums;
        return nums;
    }
}
