package lambda.DataStream.intDataStream;

import java.util.stream.IntStream;

/**
 * 过滤数组，只取数组中能被6整除的数
 * 并对过滤后的数据取平均值
 * 如果过滤之后没有数了，则平均值赋为0
 */
public class FilterArrayAndGetAvgWithDefault {

    public static void main(String[] args) {
        int nums[] = new int[]{1,3,6,10,12,15};
        double v = IntStream.of(nums).filter(t -> t % 6 == 0).average().orElseGet(() -> 0);
    }

}
