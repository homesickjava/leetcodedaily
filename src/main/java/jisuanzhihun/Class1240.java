package jisuanzhihun;

public class Class1240 {

    public static void main(String[] args) {
        System.out.println(tilingRectangle(11, 13));
    }

    public static int tilingRectangle(int n, int m) {
        if (n == m) return 1;
        int ans = 0;
        int min = n < m ? n : m;
        int max = min == n ? m : n;
        while (min <= max) {
            if (min == max) return ans + 1;
            ans++;
            int res = max - min;
            max = res > min ? res : min;
            min = max == res ? min : res;
        }

        int t = m > n ? m : n;
        int k = t == m ? n : m;
        while (min < max) {
            int res = t / 2, res2 = t - res;
            max = res > res2 ? res : res2;
            min = max == res ? res2 : res;

            ans++;

        }
        return ans;
    }


}
