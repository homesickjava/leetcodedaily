package nov;

public class Class0105 {

    public static void main(String[] args) {
        System.out.println(oneEditAway("ab", "bc"));
    }

    public static boolean oneEditAway(String first, String second) {
        int m = first.length();
        int n = second.length();
        if (Math.abs(m - n) > 1) {
            return false;
        } else if (Math.abs(m - n) == 1) {
            int k = m > n ? first.indexOf(second) : second.indexOf(first);
            if (k >= 0) {
                return true;
            } else {
                int len = m > n ? m : n;
                String longStr = len == m ? first : second;
                String shortStr = len == m ? second : first;
                int i = 0, j = 0;
                int count = 0;
                for (; i < longStr.length(); i++) {
                    if (shortStr.charAt(j) == longStr.charAt(i)) {
                        j++;
                    } else {
                        count++;
                    }
                }
                return Math.abs(m - n) + count <= 2;
            }
        } else {
            int count = 0;
            for (int i = 0; i < m; i++) {
                if (first.charAt(i) != second.charAt(i)) {
                    count++;
                }
            }
            return count <= 1;
        }
    }

}
