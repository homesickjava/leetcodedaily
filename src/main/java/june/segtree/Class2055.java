package june.segtree;

public class Class2055 {

    public static void main(String[] args) {
        String s = "***|**|*****|**||**|*";
        int queries[][] = new int[][]{{1,17},{4,5},{14,17},{5,11},{15,16}};
        int []ans = platesBetweenCandles(s,queries);
        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i]);
        }
    }

    public static int[] platesBetweenCandles(String s, int[][] queries) {
        int []ans = new int[queries.length];
        char arr[] = s.toCharArray();
        for (int i = 0; i < queries.length; i++) {
            int left = queries[i][0];
            int right = queries[i][1];
            int l = s.indexOf("|", left);
            int r = s.lastIndexOf("|", right);
            if (l == -1 || r == -1) {
                ans[i] = 0;
                continue;
            }
            if (l < r) {
                String sub = s.substring(l, r+1);
                String s1 = sub.replaceAll("|", "");
                System.out.println(sub+" ---> "+s1);
                System.out.println("|**|*****|**||".replaceAll("|",""));
                ans[i] = s1.length();
            }
        }
        return ans;
    }

}
