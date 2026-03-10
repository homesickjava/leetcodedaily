package july.race;

import java.awt.font.NumericShaper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Race1702 {

    public static void main(String[] args) {
        Race1702 obj = new Race1702();
//        int nums[] = new int[]{279,169,463,252,94,455,423,315,288,64,494,337,409,283,283,477,248,8,89,166,188,186,128};
        int nums[] = new int[]{823703329,480039933,809171582,932997750,273044544,169377999,934873215,233647188,158618699,202520394,68072925,125681501,670651183,230820178,915758279,752568096,296064268,151228344,375377293,209059107,448933132,818820630,110175008,806565076,739731036,489874660,282855112,47714602,584068185,891589173,876914517,580918354,479971782,449499425,216865394,854065554,82508309,382132812,894006664,305065615,387620257,816387629,665212188,126543967,879206027,904333398,728770713,658820347,503837967,638662017,281639650,133495536,144456727,538669949,966915953,593517802,668414263,928153417,318735728,629384449,48746121,151760257,514192873,148335554,963367452,464392190,763425250,281001523,363726765,207303869,768796407,317099854,418615735,353528229,552853579,536131170,299553121,321258134,969494602,974060371,915287366};
//        int[] nums = new int[]{368,369,307,304,384,138,90,279,35,396,114,328,251,364,300,191,438,467,183};
//        int []nums = new int[]{229,398,269,317,420,464,491,218,439,153,482,169,411,93,147,50,347,210,251,366,401};
//        int[] nums = new int[]{10,12,19,14};
        System.out.println(obj.maximumSum(nums));
    }

    public int maximumSum(int[] nums) {
        int sums[] = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            while (n != 0) {
                sums[i] += n % 10;
                n = n / 10;
            }
        }
        Map<Integer, int[]> map = new HashMap<>();
        int max = -1;
        for (int i = 0; i < sums.length; i++) {
            if (map.containsKey(sums[i])) {
                int arr[] = map.get(sums[i]);
                if (arr[2] < (arr[0] + nums[i])) {
                    int temp = arr[0];
                    arr[0] = Math.max(arr[0], nums[i]);
                    arr[1] = arr[0] == nums[i] ? temp : nums[i];
                } else {
                    arr[1] = Math.max(arr[1], nums[i]);
                }
                arr[2] = arr[0] + arr[1];
                max = Math.max(max, arr[2]);
            } else {
                int[] arr = new int[3];
                arr[0] = nums[i];
                arr[2] = nums[i];
                map.put(sums[i], arr);
            }
        }
        return max > 0 ? max : -1;
    }
}
