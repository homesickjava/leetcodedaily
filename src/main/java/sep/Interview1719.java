package sep;


public class Interview1719 {

    public static void main(String[] args) {
        int[] nums = new int[]{2,3};
        int ans[] = missingTwo(nums);
        for (int k : ans)
            System.out.println(k);
    }


    public static int[] missingTwo(int[] nums) {
        int n = nums.length + 2;
        int ans[] = new int[2];
        int i = 0;
        if (nums[nums.length - 1] < n) {
            ans[0] = n;
            if (nums[nums.length - 1] < n - 1) {
                ans[1] = n - 1;
                return ans;
            }
        }
        for (int j = 0; j < n; j++) {
            if (nums[i] == j + 1) {
                i = j;
                continue;
            } else {
                if (ans[0] == 0) {
                    ans[0] = j + 1;
                    i = j;
                } else {
                    ans[1] = i + 1;
                    i = j;
                    break;
                }
            }
        }
        return ans;
    }


}
