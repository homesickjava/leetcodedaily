package june.segtree;

public class SegTree1157 {

    public static void main(String[] args) {
        int[] nums = new int[]{1,1,1,1,1,2,2,2,2,2,2,1,1,1,1,1};
        SegTree1157 obj = new SegTree1157(nums);
        System.out.println(obj.query(3,12,6));
//        System.out.println(obj.query(0,3,3));
//        System.out.println(obj.query(2,3,2));
    }

    SegNode root;
    int[] arrCopy;
    public SegTree1157(int[] nums) {
        root = build(0, nums.length-1, nums);
        arrCopy = nums;
    }

    public SegNode build(int left, int right, int nums[]) {
        if (left > right) {
            return null;
        }
        SegNode root = new SegNode(left, right);
        if (left == right) {
            root.set(nums[left], 1);
            return root;
        }
        int mid = (left + right) >> 1;
        root.left = build(left, mid, nums);
        root.right = build(mid+1, right, nums);
        merge(root);
        return root;
    }

    public void merge(SegNode root) {
        SegNode lnode = root.left;
        SegNode rnode = root.right;
        //左右都为空
        if (lnode == null && rnode == null) return;
        //左不为空右为空
        if (lnode != null) {
            root.set(lnode.candidate, lnode.count);
        }
        //左右都不为空
        if (rnode != null){
            if (rnode.candidate == root.candidate) {
                root.set(root.candidate, root.count+rnode.count);
            } else if (root.count > rnode.count) {
                root.set(root.candidate, root.count-rnode.count);
            } else {
                root.set(rnode.candidate, rnode.count-root.count);
            }
        }
    }

    public int query(int left, int right, int threshold) {
        SegNode node = queryTree(root, left, right);
        if (node == null) return -1;
        int count = 0;
        for (int i = left; i <= right; i++) {
            if(arrCopy[i] == node.candidate) {
                count++;
            }
        }
        if (count >= threshold) return node.candidate;
        return -1;
    }

    public SegNode queryTree(SegNode root, int left, int right) {
        if (left > right || root == null) return null;
        if (root.l == left && root.r == right) return root;
        int mid = (root.l + root.r) >> 1;
        if (right <= mid) return queryTree(root.left, left, right);
        if (mid < left) return queryTree(root.right, left, right);

        SegNode leftNode = queryTree(root.left, left, mid);
        SegNode rightNode = queryTree(root.right, mid + 1, right);
        SegNode temp = new SegNode(left, right);
        temp.left = leftNode;
        temp.right = rightNode;
        merge(temp);
        return temp;
    }
}

class SegNode {
    SegNode left;
    SegNode right;
    int l;
    int r;
    int candidate;
    int count;

    public SegNode(int l, int r) {
        this.l = l;
        this.r = r;
    }

    public void set(int candidate, int count) {
        this.candidate = candidate;
        this.count = count;
    }
}