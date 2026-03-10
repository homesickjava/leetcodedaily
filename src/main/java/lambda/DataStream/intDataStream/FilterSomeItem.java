package lambda.DataStream.intDataStream;

import java.util.stream.IntStream;

/**
 * 过滤数组，只取数组中能被6整除的数
 */
public class FilterSomeItem {

    public static void main(String[] args) {
        int nums[] = new int[]{1,3,6,10,12,15};
        IntStream intStream = IntStream.of(nums).filter(t -> t % 6 == 0);
    }

}
