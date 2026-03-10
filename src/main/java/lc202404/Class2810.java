package lc202404;

public class Class2810 {

    public static void main(String[] args) {
        System.out.println(finalString("goci"));
    }

    public static String finalString(String s) {
        if (s.indexOf("i") < 0) return s;
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'i')
                ans.reverse();
            else
                ans.append(s.charAt(i));
        }
        return ans.toString();
    }



}
