package sep;


public class Race2400 {

    public static void main(String[] args) {
        Race2400 obj = new Race2400();
        System.out.println(obj.numberOfWays(1, 2, 3));
    }

    public int numberOfWays(int startPos, int endPos, int k) {
        return process(startPos, endPos, 0, k);
    }

    int ans = 0;
    public int process(int startpos, int endpos, int step, int k) {
        if (step == k && startpos == endpos) {
            ans++;

        }
        ans += process(startpos + 1, endpos, step + 1, k);
        if (startpos >= 1 ) {
            ans += process(startpos - 1, endpos, step + 1, k);
        }
        return ans;
    }



}
