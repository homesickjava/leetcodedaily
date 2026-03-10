package lc202408.ximenzi;

import java.util.Arrays;

public class GeneralTypeCompare {

    /**
     * 对数组进行升序排列，并保持原数组顺序不改变（不允许使用 Java 自带的排序方法）
     *
     * @param arr 可比较的泛型数组
     * @param <T> 实现了 Comparable 接口的泛型
     * @return 升序的数组
     */
    public static <T extends Comparable<T>> T[] sort(T[] arr) {
        // 请在这里书写代码
        int N = arr.length;
        T[] cp = Arrays.copyOf(arr, N);
        for (int i = 0; i < N; i++) {
            for (int j = N - 1; j >= 0; j--) {
                if (i < j && arr[i].compareTo(arr[j]) > 0) {
                    T tmp = cp[i];
                    cp[i] = cp[j];
                    cp[j] = tmp;
                }
            }
        }
        return cp;
    }

}
