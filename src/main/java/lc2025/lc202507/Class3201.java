package lc2025.lc202507;

public class Class3201 {

    public static void main(String[] args) {

    }

    public static int maximumLength(int[] nums) {
        int len = 0;
        int bf[] = new int[2];
        for (int i = 1; i < nums.length; i+=2) {
            bf[0] = nums[i-1] % 2;
            bf[1] = nums[i] % 2;
            if (bf[0] == bf[1] || (bf[0] == 0 && bf[1] == 1)
            || (bf[0] == 1 && bf[1] == 0)) {
                len+=2;
            } else {

            }
        }
        return 0;
    }

}
