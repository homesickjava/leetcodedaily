package j202310.hwod;

public class BW1104 {


    public static void main(String[] args) {

    }

    public static int findMaximumXOR(int[] nums) {
        int n = nums.length;
        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j || nums[i] != nums[j]) {
                    max = Math.max(max, nums[i] ^ nums[j]);
                }
            }
        }
        return max;
    }


}
