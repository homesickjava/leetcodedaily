package oct;

public class Class1822 {

    public static void main(String[] args) {
        int nums[] = new int[]{-1,-2,-3,-4,3,2,1};
        System.out.println(arraySign(nums));
    }

    public static int arraySign(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                return 0;
            } else if (nums[i] < 0) {
                count++;
            }
        }
        return count % 2 == 0 ? 1 : -1;
    }

}
