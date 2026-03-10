package june.segtree;

public class Class6104 {

    public static void main(String[] args) {
        System.out.println(countAsterisks("l|*e*et|c**o|*de|"));
    }

    static int ans = 0;
    public static int countAsterisks(String s) {
        return process(s, 0, ans, 0);
    }

    public static int process(String s, int lastidx, int ans, int idx) {
        int leftidx = lastidx;
        int rightidx = 0;
        if (lastidx == -1) {
            return ans;
        }
        if (idx%2 != 0 && lastidx!=-1) {
            leftidx = s.indexOf("|", lastidx+1);
            idx++;
        }
        if (leftidx>=0) {
            rightidx = s.indexOf("|", leftidx+1);
            idx++;
            if (idx%2!=0 && rightidx>=0) {
                String substring = s.substring(leftidx, rightidx + 1);
                char[] chars = substring.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    if (chars[i] == '*')
                        ans++;
                }
            }
            return process(s, rightidx, ans, idx);
        }
        return ans;
    }
}
