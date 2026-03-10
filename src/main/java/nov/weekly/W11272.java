package nov.weekly;


public class W11272 {

    public static void main(String[] args) {
        W11272 obj = new W11272();
        System.out.println(obj.appendCharacters("z", "abcde"));
    }

    public int appendCharacters(String s, String t) {
        char tarr[] = t.toCharArray();
        char sarr[] = s.toCharArray();
        process(tarr, sarr, 0, 0);
        return ans;
    }

    int ans = 0;
    public void process(char tarr[], char[] sarr, int i, int j) {
        if (j == sarr.length) {
            ans = i == tarr.length ? 0 : tarr.length - i;
            return;
        }
        if (i == tarr.length) {
            ans = 0;
            return;
        }
        if (tarr[i] == sarr[j]) {
            process(tarr, sarr, i + 1, j + 1);
        } else {
            process(tarr, sarr, i, j + 1);
        }
    }

}
