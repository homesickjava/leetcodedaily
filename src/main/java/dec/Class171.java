package dec;

public class Class171 {

    public static void main(String[] args) {
        System.out.println(titleToNumber("FXSHRXW"));
    }

    //FXSHRXW
    public static int titleToNumber(String columnTitle) {
        int ans = columnTitle.charAt(0) - 'A' + 1;
        for (int i = 1; i < columnTitle.length(); i++) {
            ans = ans * 26;
            ans += columnTitle.charAt(i) - 'A' + 1;
        }
        return ans;
    }


}
