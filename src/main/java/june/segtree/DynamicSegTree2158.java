package june.segtree;

public class DynamicSegTree2158 {

}

class DynamicSegTree {
    DynamicSegTree left;
    DynamicSegTree right;
    int l = 0;
    int r = 0;
    int len = 0;
    int val = 0;
    boolean plaited;

    public DynamicSegTree() {
        l = 1;
        r = 5 * (int)Math.pow(10, 4);
        len = r - l;
    }

    public DynamicSegTree(int l, int r) {
        this.l = l;
        this.r = r;
        len = r - l;
    }

    public void update(int L, int R, DynamicSegTree node) {
        if (L <= node.l && node.r <= R) {
            len = len - (R - L + 1);
        }
    }
}