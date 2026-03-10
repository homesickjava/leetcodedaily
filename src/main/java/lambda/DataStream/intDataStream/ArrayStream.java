package lambda.DataStream.intDataStream;

import java.util.stream.IntStream;

/**
 * 把 int[]数组转换成流
 */
public class ArrayStream {

    public static void main(String[] args) {
        int nums[] = new int[]{1,3,6,10,12,15};
        IntStream nums1 = IntStream.of(nums);
    }

}
