package sep;

public class Class667 {

    public static void main(String[] args) {
        int ans[] = constructArray(3, 1);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] constructArray(int n, int k) {
        if (n == 0) {
            return null;
        }
        if (n == 1 && n != k) {
            return null;
        }
        int ans[] = new int[n];
        ans[0] = 1;
        for (int i = 1; i < n; i++) {
            if (k == 1) {
                ans[i] = ans[i - 1] + k;
            } else {
                if (i == 1) {
                    ans[i] = n;
                } else if (i > 1 && i < k) {
                    ans[i] = ans[i - 1] - 1;
                } else {
                    ans[i] = ans[i - 1] + 1;
                }
            }
        }
        return ans;
    }

    public static int[] constructArray2(int n, int k) {
        if (n == 0) {
            return null;
        }
        if (n == 1 && n != k) {
            return null;
        }
        int ans[] = new int[n];
        if (n == 1 && n == k) {
            ans[0] = k;
            return ans;
        }
        ans[0] = 1;
        ans[1] = ans[0] + k;
        for (int i = 2; i < n; i++) {
            ans[i] = ans[i - 1];
            if (ans[i] >= ans[0]) {
                ans[i] = ans[i - 1] - 1;
            }
        }
        return ans;
    }

}
