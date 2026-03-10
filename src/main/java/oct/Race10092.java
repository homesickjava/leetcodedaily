package oct;

public class Race10092 {

    public static void main(String[] args) {
        int []pr = new int[]{5,2,0,3,1};
        int ans[] = findArray(pr);
        for (int k:ans)
            System.out.println(k);
    }

    /**
     * 输入：pref = [5,2,0,3,1]
     * 输出：[5,7,2,3,2]
     * 解释：从数组 [5,7,2,3,2] 可以得到如下结果：
     * - pref[0] = 5
     * - pref[1] = 5 ^ 7 = 2
     * - pref[2] = 5 ^ 7 ^ 2 = 0
     * - pref[3] = 5 ^ 7 ^ 2 ^ 3 = 3
     * - pref[4] = 5 ^ 7 ^ 2 ^ 3 ^ 2 = 1
     */
    public static int[] findArray(int[] pref) {
        if (pref == null || pref.length == 0) {
            return null;
        }
        if (pref.length == 1) {
            return pref;
        }
        int ans[] = new int[pref.length];
        int help[] = new int[pref.length];
        //ans[0]=5
        ans[0] = pref[0];
        for (int i = 1; i < pref.length; i++) {
            //ans[1]=2^5=7
            //ans[2]=2^0=2
            //ans[3]=3^0=3
            //ans[4]=3^1=2
            ans[i] = pref[i] ^ pref[i - 1];
        }
        return ans;
    }

}
