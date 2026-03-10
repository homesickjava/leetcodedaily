package od2024;

import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * F:\桌面20231206\华为OD\1\odnew\od\2023-5月之后更新（5、6、7月）\2023-5月之后更新（5、6、7月）\5月后新100A（更到7月3）
 * 阿里巴巴找黄金宝箱(V)
 */
public class Class008 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(new BufferedInputStream(System.in));
        String s = scan.nextLine();
        String[] k = s.split(",");
        int N = k.length;
        int[] arr = new int[N];
        long max = 0l;
        int n = scan.nextInt();
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(k[i]);
        }
        if (N <= n) {
            for (int m : arr) {
                max += m;
            }
        } else {
            long sum = 0;
            for (int i = 0; i < N; i++) {
                if (i <= 3) {
                    sum += arr[i];
                } else {
                    max = sum;
                    sum -= arr[i - n];
                    sum += arr[i];
                    max = Math.max(max, sum);
                }
            }
        }
        System.out.println(max);
    }

}
