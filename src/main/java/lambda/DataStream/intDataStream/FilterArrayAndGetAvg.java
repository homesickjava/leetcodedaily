package lambda.DataStream.intDataStream;

import java.util.OptionalDouble;
import java.util.stream.IntStream;

/**
 * 过滤数组，只取数组中能被6整除的数
 * 并对过滤后的数据取平均值
 */
public class FilterArrayAndGetAvg {

    public static void main(String[] args) {
        int nums[] = new int[]{1,3,6,10,12,15};
        OptionalDouble average = IntStream.of(nums).filter(t -> t % 6 == 0).average();
    }

}
