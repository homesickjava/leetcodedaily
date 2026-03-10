package june.segtree;

public class Class1157 {

        //  摩尔投票加线段树
        SegmentTreeNode root;
        int[] arrCopy;
        public Class1157(int[] arr) {
            root = build(0, arr.length - 1, arr);
            arrCopy = arr;
        }

        public int query(int left, int right, int threshold) {
            //  调用queryTree方法 返回left,right区间众数
            SegmentTreeNode node = queryTree(root, left, right);
            if (node == null) return -1;
            int count = 0;
            for (int i = left; i <= right; i++) {
                if (arrCopy[i] == node.candidate) count += 1;
            }
            if (count >= threshold) return node.candidate;
            return -1;
        }

        //利用摩尔性质对线段树进行merge
        public void merge(SegmentTreeNode root) {
            SegmentTreeNode left = root.leftChild;
            SegmentTreeNode right = root.rightChild;
            if (left == null && right == null) return;
            if (left != null) {
                root.set(left.candidate, left.count);
            }
            if (right != null) {
                if (root.candidate == right.candidate) {
                    root.count += right.count;
                } else if (root.count > right.count) {
                    root.set(root.candidate, root.count - right.count);
                } else {
                    root.set(right.candidate, right.count - root.count);
                }
            }
        }

        public SegmentTreeNode build(int left, int right, int[] nums) {
            if (left > right) return null;
            SegmentTreeNode root = new SegmentTreeNode(left, right);
            if (left == right) {
                root.set(nums[left], 1);
                return root;
            }
            int mid = left + (right - left) / 2;
            root.leftChild = build(left, mid, nums);
            root.rightChild = build(mid + 1, right, nums);
            merge(root);
            return root;
        }

        public SegmentTreeNode queryTree(SegmentTreeNode root, int left, int right) {
            if (left > right || root == null) return null;
            if (root.left == left && root.right == right) return root;
            int mid = root.left + (root.right - root.left) / 2;
            if (right <= mid) return queryTree(root.leftChild, left, right);
            if (mid < left) return queryTree(root.rightChild, left, right);

            SegmentTreeNode leftNode = queryTree(root.leftChild, left, mid);
            SegmentTreeNode rightNode = queryTree(root.rightChild, mid + 1, right);
            SegmentTreeNode temp = new SegmentTreeNode(left, right);
            temp.leftChild = leftNode;
            temp.rightChild = rightNode;
            merge(temp);
            return temp;
        }

        class SegmentTreeNode {
            SegmentTreeNode leftChild;
            SegmentTreeNode rightChild;
            int left;
            int right;
            int candidate;
            int count;

            SegmentTreeNode(int left, int right) {
                this.left = left;
                this.right = right;
                this.leftChild = null;
                this.rightChild = null;
            }

            public void set(int candidate, int count) {
                this.candidate = candidate;
                this.count = count;
            }
        }
}
