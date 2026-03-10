package august.daily;

public class Microsoft2 {

    public static void main(String[] args) {
//        System.out.println(getWTogether("RW".repeat(100000)));
    }

    public static int getWTogether(String s) {
        if (s.indexOf("R") == -1) {
            return 0;
        }
        int ans = 0;
        char arr[] = s.toCharArray();
        int begin = -1;
        for (int i = 0; i < arr.length; i++) {
            if (ans > 109) {
                return -1;
            }
            if (arr[i] == 'R') {
                if (begin == -1)
                    begin = i;
                else {
                    ans += i - begin - 1;
                    begin = i;
                }
            }
        }
        return ans;
    }
}
