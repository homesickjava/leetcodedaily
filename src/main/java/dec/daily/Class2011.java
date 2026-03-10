package dec.daily;

public class Class2011 {

    public int finalValueAfterOperations(String[] operations) {
        int ans = 0;
        for (String s : operations) {
            if (s.indexOf("++") >= 0) {
                ans += 1;
            } else {
                ans -= 1;
            }
        }
        return ans;
    }


}
