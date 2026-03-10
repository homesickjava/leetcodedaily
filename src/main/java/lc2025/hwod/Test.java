package lc2025.hwod;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNext()) {
            int a = in.nextInt();
            if (a == 0) break;
            if (a == 1) {
                System.out.println(1);
                break;
            }
            int res = 0, b = 0;
            while (a > 0) {
                b = a / 3;
                if (b == 0 && a % 3 == 0) break;
                res += b;
                a = b + (a % 3);
                if (a == 0 || a == 1 || a == 2) {
                    System.out.println(res);
                    break;
                }
            }
        }
    }

    public static void dp(int a) {
        
    }
}
