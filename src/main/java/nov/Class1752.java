package nov;


public class Class1752 {

    public static void main(String[] args) {
        int nums[] = new int[]{6,10,6};
        System.out.println(check(nums));
    }

    public static boolean check(int[] nums) {
        if (nums.length == 1) return true;
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] > nums[(i + 1) % n])
                count++;
        }
        return count <= 1;
    }

    public static boolean check3(int[] nums) {
        if (nums.length == 1) return true;
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int minIndex = 0, maxIndex = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] < min) {
                min = nums[i];
                minIndex = i;
            }
            if (nums[i] > max) {
                max = nums[i];
                maxIndex = i;
            }
        }
        minIndex = Math.min(minIndex, maxIndex + 1);
        int arr[] = new int[2 * n];
        for (int i = 0; i < 2 * n; i++) {
            arr[i] = nums[i % n];
        }
        for (int i = minIndex; i < minIndex + n - 1; i++) {
            if (arr[i] > arr[i + 1])
                return false;
        }
        return true;
    }

    public static boolean check2(int[] nums) {
        if (nums.length == 1) return true;
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] >= max) {
                max = nums[i];
                idx = i;
            }
        }
        for (int i = 0; i < n - 1; i++) {
            if (i != idx && nums[i] > nums[i + 1])
                return false;
        }
        return true;
    }

}
