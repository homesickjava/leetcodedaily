package june.segtree;

public class Class1521 {

    public static void main(String[] args) {
        Class1521 obj = new Class1521();
        int nums[] = new int[]{5,89,79,44,45,79};
        System.out.println(obj.closestToTarget(nums, 965));
    }

    public int closestToTarget(int[] arr, int target) {
//        int max = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length; i++) {
//            max = Math.max(max, arr[i]);
//        }
//        if (max < target) {
//            return target - max;
//        }
        SegTreeAnd st = new SegTreeAnd(1, arr.length, arr, target);
//        int min = st.minAnd;
        int max = st.maxAnd;
        if (max < target) {
            return target - max;
        }
//        else if (target > min && target <= max) {
//            //二分下去找  ---- query
//
//        } else if (target >0 && target <= min) {
//            //二分下去找  ---- query
//
//        } else if (target == 0) {
//            if (st.zero) {
//                return 0;
//            }
//        }


        int min = st.query(1,arr.length,st.root, target).closestTarget;
        if (min == 0)
            return min;
        SegTreeAnd nearestLar = st.root.nearestLargeNode;
        SegTreeAnd nearestSma = st.root.nearestSmallNode;
        int min2 = Integer.MAX_VALUE;
        if (nearestLar != null) {
            min2 = st.query(nearestLar.l, nearestLar.r+1, st.root, target).closestTarget;
        } else if (nearestSma != null) {
            min2 = st.query(nearestSma.l, nearestSma.r-1, st.root,target).closestTarget;
        }
        return Math.min(min, min2);
    }

    /*
    public int closestToTarget(int[] arr, int target) {
        SegTreeAnd obj = new SegTreeAnd(arr, target);
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < obj.min.length; i++) {
            min = Math.min(min, obj.min[i]);
        }
        for (int L = 1; L <= arr.length; L++) {
            for (int R = L; R <= arr.length; R++) {
                int ans = obj.query(L, R, 1, obj.N, 1);
                min = Math.min(min, Math.abs(ans - target));
                if (min == 0) {
                    break;
                }
            }
        }
        return min;
    }
     */
}

//求 & 的线段树
class SegTreeAnd{
    SegTreeAnd root;
    SegTreeAnd left;
    SegTreeAnd right;
    SegTreeAnd nearestSmallNode;
    SegTreeAnd nearestLargeNode;
    int l;
    int r;
    int minAnd;
    int maxAnd;
    int closestTarget;
    boolean zero;

    /*
    public int arr[];
    public int min[];
     */
    int N;

    public SegTreeAnd(){}

    public SegTreeAnd(int l, int r, int[] nums,int target) {
        root = new SegTreeAnd();
        root.l = l;
        root.r = r;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 4 == 0) {
                zero = true;
                break;
            }
        }
//        N = nums.length + 1;
//        int and = nums[0];
//        root.minAnd = and;
//        int tar = Math.abs(root.minAnd - target);
//        root.closestTarget = Math.min(Integer.MAX_VALUE, tar);
//        for (int i = 1; i < r; i++) {
//            and = and & nums[i];
//            root.minAnd = and;
//            tar = Math.abs(this.minAnd - target);
//            root.closestTarget = Math.min(this.closestTarget, tar);
//        }
        build(l, r, nums, target, root);
    }

    /*
    public SegTreeAnd(int nums[], int target) {
        arr = new int[N<<2];
        min = new int[N<<2];
        this.target = target;
        for (int i = 0; i < nums.length; i++) {
            arr[i+1] = nums[i];
        }
        build(1, N, 1);
    }

    public void set(int nums[], int target) {
        N = nums.length + 1;
        int and = nums[0];
        for (int i = l; i <= r; i++) {
            and = and & nums[i];
        }
    }
    */

    public SegTreeAnd build(int l, int r, int nums[], int target, SegTreeAnd node) {
        if (node == null) {
            node = new SegTreeAnd();
            node.l = l;
            node.r = r;
        }
        if (l == r) {
            node.minAnd = nums[l-1];
            node.maxAnd = nums[l-1];
            node.closestTarget = Math.abs(node.minAnd - target);
            return node;
        }
        int min = (l + r) >> 1;
        node.left = build(l, min, nums, target, node.left);
        node.right = build(min+1, r, nums, target, node.right);
        merge(node, target);
        return node;
    }


    /*
    public void build(int l, int r, int rt) {
        if (l == r) {
            min[rt] = arr[l];
            return;
        }
        int mid = (l + r) >> 1;
        build(l, mid, rt<<1);
        build(mid+1, r, rt<<1|1);
        pushUp(rt);
    }

    public void pushUp(int rt) {
        min[rt] = min[rt<<1] & min[rt<<1|1];
    }
     */


    public void merge(SegTreeAnd root, int target) {
        if (root == null)
            return;
        while (root.left != null && root.right != null) {
            root.minAnd = root.left.minAnd & root.right.minAnd;
            root.maxAnd = Math.max(root.left.maxAnd, root.right.maxAnd);
            int n = Math.abs(root.minAnd - target);
            int l = Math.abs(root.left.minAnd - target);
            int r = Math.abs(root.right.minAnd - target);
            root.closestTarget = Math.min(n, l);
            root.closestTarget = Math.min(root.closestTarget, r);
        }
        while (root.left != null) {
            root.minAnd = root.left.minAnd;
            root.maxAnd = root.left.maxAnd;
            root.closestTarget = Math.min(root.closestTarget, root.left.closestTarget);
        }
        while (root.right != null) {
            root.minAnd = root.right.minAnd;
            root.maxAnd = root.right.maxAnd;
            root.closestTarget = Math.min(root.closestTarget, root.right.closestTarget);
        }

//        if (root.closestTarget == (root.minAnd - target)) {
//            root.nearestLargeNode = root;
//        } else if (root.closestTarget == (target - root.minAnd)) {
//            root.nearestSmallNode = root;
//        } else if (root.left != null && root.closestTarget == (root.left.minAnd - target)) {
//            root.nearestLargeNode = root.left;
//        } else if (root.left != null && root.closestTarget == (target - root.left.minAnd)) {
//            root.nearestSmallNode = root.left;
//        } else if (root.right != null && root.closestTarget == (root.right.minAnd - target)) {
//            root.nearestLargeNode = root.right;
//        } else if (root.right != null && root.closestTarget == (target - root.right.minAnd)) {
//            root.nearestSmallNode = root.root;
//        }
    }

    public SegTreeAnd query(int L, int R, SegTreeAnd node, int target) {
        if (node == null) {
            return null;
        }
        if (L <= node.l && node.r <= R) {
            return node;
        }
        int mid = (node.l + node.r) >> 1;
        int left = Integer.MAX_VALUE;
        int right = Integer.MAX_VALUE;
        if (L <= mid) {
            left = query(L, mid, node.left, target).minAnd;
        }
        if (R > mid) {
            right = query(mid+1, R, node.right, target).minAnd;
        }
        if (left != Integer.MAX_VALUE && right != Integer.MAX_VALUE) {
            node.minAnd = left & right;
            node.maxAnd = Math.max(left, right);
            node.closestTarget = Math.min(node.closestTarget, Math.abs(node.minAnd - target));
        } else if (left != Integer.MAX_VALUE) {
            node.minAnd = left;
            node.maxAnd = left;
            node.closestTarget = Math.min(node.closestTarget, Math.abs(node.minAnd - target));
        } else {
            node.minAnd = right;
            node.maxAnd = right;
            node.closestTarget = Math.min(node.closestTarget, Math.abs(node.minAnd - target));
        }
        return node;
    }

    /*
    public int query(int L, int R, int l, int r, int rt) {
        if (r < l) {
            return -1000000000;
        }
        if (L <= l && r <= R) {
            return min[rt];
        }
        int mid = (l + r) >> 1;
        int left = Integer.MIN_VALUE;
        int right = Integer.MIN_VALUE;
        if (L <= mid) {
            left = query(L, R, l, mid, rt<<1);
        }
        if (R > mid) {
            right = query(L, R, mid+1, r, rt<<1|1);
        }
        pushUp(rt);
        if (left != Integer.MIN_VALUE && right != Integer.MIN_VALUE)
            return left & right;
        else if (left != Integer.MIN_VALUE)
            return left;
        else return right;
    }
     */
}