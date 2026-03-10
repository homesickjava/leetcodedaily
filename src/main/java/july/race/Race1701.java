package july.race;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Race1701 {

    public static void main(String[] args) {
        Race1701 obj = new Race1701();
        int num[] = new int[]{1,3,2,1,3,2,2};
//        int num[] = new int[]{1,2,3,4,5};
        int ans[] = obj.numberOfPairs(num);
        System.out.println(ans[0]+"  "+ans[1]);
    }

    public int[] numberOfPairs(int[] nums) {
        int ans[] = new int[2];
        if (nums.length == 0) {
            ans[0] = 0;
            ans[1] = 1;
            return ans;
        }
        Map<Integer, Integer> exitst = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (exitst.containsKey(nums[i])) {
                exitst.put(nums[i], (exitst.get(nums[i])+1)%2);
            } else {
                exitst.put(nums[i], 1);
            }
        }
        for (int k  : exitst.keySet()) {
            if (exitst.get(k) != 0) {
                ++ans[1];
            }
        }
        ans[0] = (nums.length - ans[1])/2;
        return ans;
    }

}
