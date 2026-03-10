package dec.daily;

public class Class1785 {

    public static void main(String[] args) {
        int []nums = new int[]{};//100000个1000000
        System.out.println(minElements(nums, 1000000, -1000000000));
        // -101,000,000,000  除以  1000000
        // 101000
    }

    public static int minElements(int[] nums, int limit, long goal) {
        long sum = 0;
        int mod = 1000000007;
        for (int i = 0; i < nums.length; i++) {
            sum += (nums[i] % mod);
        }
        if (goal == sum) return 0;
        goal -= sum;
        int ans = Math.abs(goal) % limit == 0 ? 0 : 1;
        ans += Math.abs(goal) / limit;
        return ans;
    }


}
