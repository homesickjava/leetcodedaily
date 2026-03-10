package lc2026.lc202603;

public class Class1758 {

    public static void main(String[] args) {
        System.out.println(minOperations("10010100"));
    }

    public static int minOperations(String s) {
        int n = s.length();
        int ans = 0, ans2 = 0;
        char[] arr = s.toCharArray();
        for (int i = 0; i + 1 < n; i++) {
            if (arr[i + 1] == arr[i]) {
                arr[i + 1] = arr[i] == '0' ? '1' : '0';
                ans++;
            }
        }
        arr = s.toCharArray();
        arr[0] = arr[0] == '1' ? '0' : '1';
        ans2++;
        for (int i = 0; i + 1 < n; i++) {
            if (arr[i + 1] == arr[i]) {
                arr[i + 1] = arr[i] == '0' ? '1' : '0';
                ans2++;
            }
        }
        return Math.min(ans, ans2);
    }

}
