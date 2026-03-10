package august.daily;

public class Race2002 {

    public static void main(String[] args) {
        System.out.println(secondsToRemoveOccurrences("0110101"));
    }

    public static int secondsToRemoveOccurrences(String s) {
        int ans = 0;
        while (s.indexOf("01") >= 0) {
            s = s.replaceAll("01","10");
            ans++;
        }
        return ans;
    }


}
