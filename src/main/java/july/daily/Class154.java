package july.daily;

import java.net.PortUnreachableException;

public class Class154 {

    public static void main(String[] args) {
        Class154 obj = new Class154();
        int nums[] = new int[]{3,3,1,3};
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
        int mid = (l + r) >> 1;
        if (l == r)
            return nums[l];
        if (r - l == 1) {
            if (nums[l] > nums[r])
                ans = nums[r];
            else
                ans = nums[l];
        }
        if (r - l > 1) {
            if (nums[mid] > nums[nums.length - 1]) {
                ans = process(nums, mid + 1, r);
            } else if (nums[mid] < nums[nums.length - 1]){
                ans = process(nums, l, mid);
            } else {
                ans = Math.min(process(nums, l, mid), process(nums, mid+1, r));
            }
        }
        return ans;
    }
}
