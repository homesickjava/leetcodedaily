package j202308.hwod;

public class Class2511 {

    public static void main(String[] args) {
        int[] forts = new int[]{-1,-1,0,1,0,0,1,-1,1,0};
        System.out.println(captureForts2(forts));
    }

    public static int captureForts(int[] forts) {
        int n = forts.length;
        int d = -1, w = -1, ans = 0, res = 0;
        for (int i = 0; i < n; i++) {
            if (forts[i] == -1) {
                if (w != -1)
                    ans = Math.max(ans, res);
                res = 0;
                d = i;
                w = -1;
            }
            else if (forts[i] == 0) {
                res++;
            } else {
                if (d != -1)
                    ans = Math.max(ans, res);
                w = i;
                d = -1;
                res = 0;
            }
        }
        return ans;
    }


    public static int captureForts2(int[] forts) {
        int n = forts.length;
        int pre = -1, ans = 0;
        for (int i = 0; i < n; i++) {
            if (forts[i] == -1 || forts[i] == 1) {
                if (pre >= 0 && forts[i] != forts[pre]) {
                    ans = Math.max(ans, i - pre - 1);
                }
                pre = i;
            }
        }
        return ans;
    }

}
