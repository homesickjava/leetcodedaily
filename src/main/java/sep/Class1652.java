package sep;

public class Class1652 {

    public static void main(String[] args) {
        Class1652 obj = new Class1652();
        int code[] = new int[]{2,4,9,3};
        int []ans = obj.decrypt(code, -2);
        for (int k : ans)
            System.out.println(k);
    }

    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int ans[] = new int[n];
        for (int i = 0; i < n; i++) {
            int count = 0;
            int sum = 0;
            if (k > 0) {
                int next = i;
                while (count < k) {
                    next = getNext(next++, code);
                    sum += code[next];
                    count++;
                }
                ans[i] = sum;
            } else if (k < 0) {
                int pre = i;
                while (count < Math.abs(k)) {
                    pre = getPre(pre--, code);
                    sum += code[pre];
                    count++;
                }
                ans[i] = sum;
            } else {
                ans[i] = 0;
            }
        }
        return ans;
    }

    public int getNext(int i, int arr[]) {
        int next = 0;
        int n = arr.length;
        if (i == n - 1) {
            next = 0;
        } else {
            next = i + 1;
        }
        return next;
    }

    public int getPre(int i, int arr[]) {
        int pre = 0;
        int n = arr.length;
        if (i == 0) {
            pre = n - 1;
        } else {
            pre = i - 1;
        }
        return pre;
    }
}
