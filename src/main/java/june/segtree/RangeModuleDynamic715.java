package june.segtree;

public class RangeModuleDynamic715 {

    public static void main(String[] args) {
        RangeModuleDynamic715 obj = new RangeModuleDynamic715();
        obj.addRange(10,20);
        System.out.println(obj.queryRange(10,14));
        obj.removeRange(14,16);
        System.out.println(obj.queryRange(10,14));
        System.out.println(obj.queryRange(13,15));
        System.out.println(obj.queryRange(16,17));
    }

    public DynamicNode root;
    public int size;

    public RangeModuleDynamic715() {
        root = new DynamicNode();
        size = (int)Math.pow(10, 9);
        root.l = 1;
        root.r = size;
    }

    public void addRange(int left, int right) {
        add(root, left, right);
    }

    private void add(DynamicNode C, int l, int r) {
        if (l <= C.l && C.r > r) {
            C.cover = true;
            return;
        }
        int mid = (C.l + C.r) >> 1;
        if (l <= mid) {
            if (C.left == null) {
                C.left = new DynamicNode();
                C.left.l = l;
                C.left.r = mid;
            }
            add(C.left, l, r);
        }
        if (r > mid) {
            if (C.right == null) {
                C.right = new DynamicNode();
                C.right.l = mid;
                C.right.r = r;
            }
            add(C.right, l, r);
        }
        pushUp(C);
    }


    public boolean queryRange(int left, int right) {
        return query(left, right, root);
    }

    private boolean query(int left, int right, DynamicNode C) {
        if (left <= C.l && C.r > right) {
            return C.cover;
        }
        int mid = (C.l + C.r) >> 1;
        boolean lans = false, rans = false;
        if (left <= mid)
            lans = query(left, mid, C.left);
        if (right > mid)
            rans = query(mid+1, right, C.right);
        pushUp(C);
        return lans && rans;
    }

    public void removeRange(int left, int right) {
        remove(left, right, root);
    }

    private void remove(int left, int right, DynamicNode C) {
        if (left <= C.l && C.r > right) {
            C.cover = false;
        }
        int mid = (C.l + C.r) >> 1;
        if (left <= mid)
            remove(left, mid, C.left);
        if (right > mid)
            remove(mid+1, right, C.right);
        pushUp(C);
    }

    public void pushUp(DynamicNode C) {
        if (C.left != null && C.right != null) {
            C.cover = C.left.cover && C.right.cover;
        } else if (C.left != null) {
            C.cover = C.left.cover;
        } else {
            C.cover = C.right.cover;
        }
    }
}

class DynamicNode {
    public int l;
    public int r;
    boolean cover;
    DynamicNode left;
    DynamicNode right;
}