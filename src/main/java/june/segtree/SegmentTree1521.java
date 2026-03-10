package june.segtree;

public class SegmentTree1521 {
}


class SeTreeNode {
    int max = 0;
    boolean zero = false;
    int maxSmall;
    int minLarge;
    int maxAnd;
    int minAnd;
    int favorit;
    SeTreeNode left;
    SeTreeNode right;

    public SeTreeNode(int []nums, int target) {
        int and = nums[0];
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
            if (nums[i]%4 == 0)
                zero = true;
            if (nums[i] - target < 0) {
                maxSmall = Math.min(maxSmall, Math.abs(nums[i] - target));
            }
            if (nums[i] - target > 0) {
                minLarge = Math.min(minLarge, Math.abs(nums[i] - target));
            }
            if (Math.abs(nums[i] - target) == 0) {
                favorit = 0;
            }
            if (i > 0) {
                and = and & nums[i];
                if (and - target > 0) {
                    maxAnd = Math.min(maxAnd, Math.abs(and - target));
                }
                if (and - target < 0) {
                    minAnd = Math.min(minAnd, Math.abs(and - target));
                }
                if (Math.abs(and - target) == 0) {
                    favorit = 0;
                }
            }
        }
    }

    public void build(int []nums, int target) {

    }
}