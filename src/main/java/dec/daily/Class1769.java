package dec.daily;

public class Class1769 {

    public static void main(String[] args) {
        int []ans = minOperations2("001011");
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] minOperations2(String boxes) {
        int left = boxes.charAt(0) - '0', right = 0, operations = 0;
        int n = boxes.length();
        for (int i = 1; i < n; i++) {
            if (boxes.charAt(i) == '1') {
                right++;
                operations += i;
            }
        }
        int res[] = new int[n];
        res[0] = operations;
        for (int i = 1; i < n; i++) {
            operations += left - right;
            if (boxes.charAt(i) == '1') {
                left++;
                right--;
            }
            res[i] = operations;
        }

        return res;
    }

    public static int[] minOperations(String boxes) {
        int n = boxes.length();
        int []ans = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n ; j++) {
                if (boxes.charAt(j) == '1')
                    ans[i] +=  Math.abs(i - j);
            }
        }
        return ans;
    }

}
