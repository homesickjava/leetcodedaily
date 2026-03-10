package oct;


public class Race10093 {

    public static void main(String[] args) {
        System.out.println(robotWithString("bydizfve"));
    }

    /**
     输入：s = "bac"
     输出："abc"
     解释：用 p 表示写出来的字符串。
     执行第一个操作两次，得到 p="" ，s="c" ，t="ba" 。
     执行第二个操作两次，得到 p="ab" ，s="c" ，t="" 。
     执行第一个操作，得到 p="ab" ，s="" ，t="c" 。
     执行第二个操作，得到 p="abc" ，s="" ，t="" 。
     */
    public static String robotWithString(String s) {
        if (s == null || s.length() == 0) {
            return null;
        }
        if (s.length() == 1) {
            return s;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder stacksb = null;
        String rev = null;
        while (s.length() > 0) {
            int mini = getMinChar(s);
            if (rev != null && rev.compareTo(s.charAt(mini)+"") < 0) {
                sb.append(rev);
            } else {
                sb.append(s.charAt(mini));
            }
            if (s.length() == 1) {
                sb.append(s);
            }
            stacksb = new StringBuilder(s.substring(0, mini));
            rev = stacksb.reverse().toString();
            s = s.substring(mini+1);
        }
        if (stacksb.length() > 0) {
            sb.append(stacksb);
        }
        return sb.toString();
    }

    public static int getMinChar(String s) {
        int min = 'z';
        int minidx = 0;
        for (int i = 0; i < s.length(); i++) {
            if (min > (int)s.charAt(i)){
                minidx = i;
            }
            min = Math.min(min, (int)s.charAt(i));
        }
        return minidx;
    }
}
