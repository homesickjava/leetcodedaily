package dec.weekly.lc;

public class W12182 {

    public static void main(String[] args) {
        W12182 obj = new W12182();
        System.out.println(obj.smallestValue(4));
    }

    public int smallestValue(int n) {
        if (n <= 5) return n;
        getAllValue(n, 2);
        getValue(allValue, 2);
        return m;
    }
    int m = 0;
    public void getValue(int n, int k) {
        if (n == k) {
            m = k;
            return;
        }
        if (n % k == 0) {
            if (n/k + k == n) {
                m = n;
                return;
            }
            getValue(n / k + k, 2);
        } else {
            getValue(n, k + 1);
        }
    }

    int allValue;
    public void getAllValue(int n, int k) {
        if (n == 1) {
            for (int i = 2; i < allValue; i++) {
                if (allValue % i == 0) {
                    int p = allValue;
                    allValue = 0;
                    getAllValue(p, i);
                    break;
                }
            }
            return;
        }
        if (n % k == 0) {
            if (n / k + k == n) {
                allValue += n;
                for (int i = 2; i < allValue; i++) {
                    if (allValue % i == 0) {
                        int p = allValue;
                        allValue = 0;
                        getAllValue(p, i);
                        break;
                    }
                }
                return;
            }
            allValue += k;
            getAllValue(n / k, k);
        } else {
            getAllValue(n, k + 1);
        }
    }
}
