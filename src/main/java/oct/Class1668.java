package oct;

public class Class1668 {

    public static void main(String[] args) {
        System.out.println(maxRepeating("ababc", "ba"));
    }

    public static int maxRepeating(String sequence, String word) {
        int ans = 0;
        int start = sequence.indexOf(word);
        if (start == -1) {
            return 0;
        }
        int count = 0;
        int end = start + word.length();
        while (start < sequence.length() && end < sequence.length() + 1) {
            if (sequence.substring(start, end).equals(word.repeat(count+1))) {
                count++;
                end += word.length();
            } else {
                ans = Math.max(ans, count);
                start = sequence.indexOf(word, ++start);
                end = start + word.length();
                count = 0;
                if (start == -1 || (start != -1 && end > sequence.length())) {
                    break;
                }
            }
        }
        return Math.max(ans, count);
    }

    public static int getIndexOf(String s1, String s2) {
        if (s1 == null || s2 == null || s2.length() < 1 ||
        s1.length() < s2.length()) {
            return -1;
        }
        char[] str1 = s1.toCharArray();
        char[] str2 = s2.toCharArray();
        int x = 0;
        int y = 0;
        int next[] = getNextArray(str2);
        while (x < str1.length && y < str2.length) {
            if (str1[x] == str2[y]) {
                x++;
                y++;
            } else if (next[y] == -1) {
                x++;
            } else {
                y = next[y];
            }
        }
        return y == str2.length ? x - y : -1;
    }

    public static int[] getNextArray(char []str2) {
        if (str2.length == -1) {
            return new int[]{-1};
        }
        int next[] = new int[str2.length];
        next[0] = -1;
        next[1] = 0;
        int i = 2;
        int cn = 0;
        while (i < next.length) {
            if (str2[i - 1] == str2[cn]) {
                next[i++] = ++cn;
            }
        }
        return next;
    }

}
