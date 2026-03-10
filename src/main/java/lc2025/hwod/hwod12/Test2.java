package lc2025.hwod.hwod12;

import java.util.Scanner;

public class Test2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // 注意 hasNext 和 hasNextLine 的区别
            while (in.hasNextInt()) { // 注意 while 处理多个 case
            int N = in.nextInt();
            int arr[] = new int[N];
            for (int i = 0; i < N; i++) {
                arr[i] = in.nextInt();
            }
            int L = in.nextInt();
            int R = in.nextInt();
            int ans = 0;
            int l = 0, r = 0;
            long sum = 0l;
            while (l <= r && r < N) {
                sum += arr[r];
                if (sum >= L && sum <= R) ans++;
                r++;
            }
            System.out.println(ans);
        }
    }
}