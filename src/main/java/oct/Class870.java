package oct;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.stream.IntStream;

public class Class870 {

    public static void main(String[] args) {
        int num1[] = new int[]{8,2,4,4,5,6,6,0,4,7}; //{817556235,232246148,424291784,13856114,113666578,513996259,791310549,341026786,319348491,40812144};
        int num2[] = new int[]{0,8,7,4,4,2,8,5,2,0}; //{99616046,148514886,206257807,569848817,358893433,977727091,284109958,856279522,91774240,527604738};
        int ans[] = advantageCount(num1, num2);
        for (int k : ans)
            System.out.println(k);
    }

    /*
    public static int[] advantageCount2(int[] nums1, int[] nums2) {
        var n = nums1.length;
        var ans = new int[n];
        Arrays.sort(nums1);
        var ids = IntStream.range(0, n).boxed().toArray(Integer[]::new);
        Arrays.sort(ids, (i, j) -> nums2[i] - nums2[j]);
        int left = 0, right = n - 1;
        for (var x : nums1)
            ans[x > nums2[ids[left]] ? ids[left++] : ids[right--]] = x;
        return ans;
    }
    */

    /**
     * nums1 = [2,7,11,15]
     * nums2 = [1,10,4,11]
     * 排序后：
     * nums1 = [2,7,11,15]
     * nums2 = [1,4,10,11]
     */
    public static int[] advantageCount(int[] nums1, int[] nums2) {
        int N = nums1.length;
        int[] ans = new int[N];
        Arrays.sort(nums1);
        Integer[] Ids = IntStream.range(0, N).boxed().toArray(Integer[]::new);
        Arrays.sort(Ids, (i, j) -> nums2[i] - nums2[j]);
        int left = 0;
        int right = N - 1;
        for (int x : nums1)
            ans[x > nums2[Ids[left]] ? Ids[left++] : Ids[right--]] = x;
        return ans;
    }
}
