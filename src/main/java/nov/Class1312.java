package nov;

public class Class1312 {

    public int minInsertions(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        int L = 0, R = n - 1;
        while (L <= R && R < n) {
            if (s.charAt(L) != s.charAt(R)) {

            } else {
                L++;
                R--;
            }
        }
        return 0;
    }


}
