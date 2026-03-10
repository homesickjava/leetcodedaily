package mode.array;

import java.util.Arrays;
import java.util.Comparator;

public class OrderOfArray {

    public static void main(String[] args) {
        int nums[] = new int[]{1,3,-1,-3,5,3,6,7};
        //顺序
        int arr[] = Arrays.stream(nums).boxed()
                        .sorted(Comparator.naturalOrder())
                        .mapToInt(Integer::intValue)
                        .toArray();
        for (int k : arr)
            System.out.println(k);

        //倒序
        arr = Arrays.stream(nums).boxed()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();
        for (int k : arr)
            System.out.println(k);
    }

}
