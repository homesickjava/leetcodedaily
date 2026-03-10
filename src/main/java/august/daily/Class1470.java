package august.daily;

public class Class1470 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,2,3,4,4,3,2,1};
        int ans[] = shuffle(nums, 4);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] shuffle(int[] nums, int n) {
        int[] ans1 = new int[n];
        int[] ans2 = new int[n];
        for (int i = 0; i < n; i++) {
            ans1[i] = nums[i];
        }
        for (int i = n; i < nums.length; i++) {
            ans2[i-n] = nums[i];
        }
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                res[i] = ans1[i/2];
            } else {
                res[i] = ans2[i/2];
            }
        }
        return res;
    }

}
