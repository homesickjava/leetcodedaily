package od2024;

import java.io.BufferedInputStream;
import java.util.*;

/**
 * F:\桌面20231206\华为OD\1\odnew\od\2023-5月之后更新（5、6、7月）\2023-5月之后更新（5、6、7月）\5月后新100A（更到7月3）
 * 第三题 阿里巴巴找黄金宝箱(II)
 */
public class Class006 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(new BufferedInputStream(System.in));
        String s = scan.nextLine();
        String[] k = s.split(",");
        int N = k.length;
        int[] arr = new int[N];
        Map<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(k[i]);
            int count = map.containsKey(arr[i]) ? map.get(arr[i]) : 0;
            map.put(arr[i], count + 1);
        }
        Map<Integer, Integer> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .forEachOrdered(e -> finalMap.put(e.getKey(), e.getValue()));
        int half = N / 2;
        int ans = 0;
        long sum = 0l;
        for (Map.Entry<Integer, Integer> entry : finalMap.entrySet()) {
            int v = entry.getValue();
            sum += v;
            ans++;
            if (sum >= half) {
                System.out.println(ans);
                break;
            }
        }
    }

}
