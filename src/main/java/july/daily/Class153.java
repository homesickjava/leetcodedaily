package july.daily;

public class Class153 {

    public static void main(String[] args) {
        Class153 obj = new Class153();
        int nums[] = new int[]{2,3,1};
        System.out.println(obj.findMin(nums));
    }

    public int findMin(int[] nums) {
        if (nums == null || nums.length == 0)
            return -1;
        if (nums.length == 1)
            return nums[0];
        if (nums[0] > nums[1])
            return nums[1];
        if (nums[0] < nums[nums.length - 1])
            return nums[0];
        return process(nums, 0, nums.length - 1);
    }

    public int process(int []nums, int l, int r) {
        int ans = Integer.MAX_VALUE;
        if (l == r)
            return nums[l];
        if (r - l == 1) {
            if (nums[l] > nums[r])
                ans = nums[r];
            else
                ans = nums[l];
        }
        if (r - l > 1) {
            int mid = (l + r) >> 1;
            if (nums[mid] > nums[nums.length - 1]) {
                ans = process(nums, mid + 1, r);
            } else {
                ans = process(nums, l, mid);
            }
        }
        return ans;
    }
}
