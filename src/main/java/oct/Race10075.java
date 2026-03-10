package oct;

public class Race10075 {

    public static void main(String[] args) {
        int [][]ans = sandyLandManagement(5);
        for (int k[]: ans) {
            for (int m: k) {
                System.out.print(m);
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static int[][] sandyLandManagement(int size) {
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return new int[][]{{1,1}};
        }
        int n = (size-1)*2 + 1;
        if (size > 3) {
            int k = size - 3;
            int mid = k / 2;
            if (k % 2 == 0) {
                n += (k / 2) * (k + 1);
            } else {
                n += (k / 2) * (k + 1) + (k / 2 + 1);
            }
        }
        int[][] ans = new int[n][2];
        ans[0] = new int[]{1, 1};
        int i = 1;
        int ansidx = i;
        while (i < size){
            ans[ansidx++] = new int[]{i+1,1};
            ans[ansidx++] = new int[]{i+1, 2*(i+1)-1};
            i++;
        }
        if (size > 3) {
            for (int j = 4; j <= size; j++) {
                int k = 4;
                while (k <= 2 * j - 4) {
                    ans[ansidx++] = new int[]{j, k};
                    k = k + 2;
                }
            }
        }
        return ans;
    }


}
