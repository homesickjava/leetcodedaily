package oct;


public class Class10 {

    public static void main(String[] args) {
//        System.out.println("ccc".matches(".*"));
        System.out.println(isMatch3("aab", "a*"));
    }

    public static boolean isMatch(String s, String p) {
        if (p.isEmpty()) return s.isEmpty();
        //匹配第一个字符
        boolean first_match = !s.isEmpty() && (p.charAt(0) == s.charAt(0) || p.charAt(0) == '.');
        if (p.length() >= 2 && p.charAt(1) == '*') {
            //任意字符的匹配
            return isMatch(s, p.substring(2)) || (first_match && isMatch(s.substring(1), p));
        } else {
            //匹配单个字符
            //第一个字符匹配成功，匹配下个字符
            return first_match && isMatch(s.substring(1), p.substring(1));
        }
    }

    public static boolean isMatch3(String s, String p) {
        if (p.isEmpty()) return s.isEmpty();
        int N = s.length();
        int M = p.length();
        boolean dp[][] = new boolean[N][M];
        dp[0][0] = s.charAt(0) == p.charAt(0) || p.charAt(0) == '.';
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (i >= 1 && j >= 2)
                    dp[i][j] = dp[i][j - 2] || dp[i - 1][j];
                else
                    dp[i][j] = dp[i][j] || dp[i - 1][j - 1];
            }
        }
        return dp[N - 1][M - 1];
    }

    public static boolean isMatch2(String s, String p) {
        if (!p.contains("*") && !p.contains("."))
            return s.equals(p);
        char sArr[] = s.toCharArray();
        char pArr[] = p.toCharArray();
        if (!p.contains("*")) {
            return process(sArr, pArr, 0, 0);
        } else {
            String pStrs[] = p.split("\\*");
            int i = 0;
            for (String ps : pStrs) {
                while (i < s.length()) {
                    if (ps.contains(String.valueOf(s.charAt(i)))) {

                    }
                }
            }
        }
        return false;
    }

    //sArr来到i位置，和 pArr来到j位置，匹配情况
    public static boolean process(char sArr[], char pArr[], int i, int j) {
        if (i == sArr.length - 1 && j == pArr.length - 1) {
            return (pArr[j] == '.' || pArr[j] == '*' ? true :
                        sArr[i] == pArr[j]);
        }
        if (pArr[j] == '.') {
            return process(sArr, pArr, i + 1, j + 1);
        } else if (pArr[j] == '*') {
            int k = j;
            while (k < pArr.length && (pArr[k] == '.' || pArr[k] == '*')) {
                k++;
            }
            k--;
            j = k;
            return process(sArr, pArr, i + 1, j + 1);
        }
        else {
            if (sArr[i] != pArr[j])
                return false;
            return process(sArr, pArr, i + 1, j + 1);
        }
    }

}
