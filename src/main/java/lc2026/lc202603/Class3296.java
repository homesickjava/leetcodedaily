package lc2026.lc202603;


import java.util.Arrays;

public class Class3296 {

    public static void main(String[] args) {
        int []workerTimes = new int[]{1};
        System.out.println(minNumberOfSeconds(5, workerTimes));
    }

    public static long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        int N = workerTimes.length;
        int H = mountainHeight;
        //===============第一部分：每个人必须工作的部分============================
        //1. 先计算每个人必须工作1米，dp初始长度为LEN = H - N
        //1_1：每个人都必须工作1米后，剩余的高度为H - N
        H -= N;
        //1_1: 每个人都必须工作1米，所花费的时间
        Arrays.sort(workerTimes);
        long sum = workerTimes[N - 1];
        if (H <= 0) return sum;

        long left = 0, right = sum, mid = 0;
        int restH = H, m = 1;
        int slow = workerTimes[N - 1];
        while (restH > 0) {
            m++;
            restH--;
        }
        right += slow * m * (m + 1) / 2;
        while (left <= right) {
            mid = (left + right) / 2;
            if (H == mid) {
                sum += mid;
                break;
            } else if (H > mid) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return sum;
    }

}
