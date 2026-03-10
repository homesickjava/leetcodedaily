package oct;

public class Class14 {

    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        int l = 0, r = l + 1;
        String sub = strs[0].substring(l, r);
        for (int i = 1; i < strs.length; i++) {
            if (strs[i].indexOf(sub) < 0) {

            }
        }
        return "";
    }

}
