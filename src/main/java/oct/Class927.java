package oct;



public class Class927 {

    public static void main(String[] args) {
        int []arr = new int[]{1,0,1,0,1};
        int[] ans = threeEqualParts(arr);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] threeEqualParts(int[] arr) {
        int n = 0; // 1 的总的个数
        int ans[] = new int[]{-1, -1};  // 初始化返回结果
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                n++;
            }
        }
        if (n == 0) {
            ans[0] = 0;
            ans[1] = 2;
            return ans;
        }
        if (n % 3 == 0) { //如果1的总个数能被3整除
            int count = n / 3;  //平均的1的个数
            int k = 0;
            int zerocount[] = new int[3];
            int zerocountidx = 0;
            int idxzc = 0;
            int ansidx = 0;
            for (int i = arr.length - 1; i >= 0; i++) {
                if (k==0 && arr[i] == 0) {
                    zerocount[zerocountidx]++;
                }
                if (arr[i] == 1) {

                }
            }
        }
        return ans;
    }


    public static int[] threeEqualParts3(int[] arr) {
        int n = 0; // 1 的总的个数
        int ans[] = new int[]{-1, -1};  // 初始化返回结果
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                n++;
            }
        }
        if (n == 0) {
            ans[0] = 0;
            ans[1] = 2;
            return ans;
        }
        if (n % 3 == 0) { //如果1的总个数能被3整除
            int count = n / 3;  //平均的1的个数
            int k = 0;
            int zerocount[] = new int[3];
            int idxzc = 0;
            int ansidx = 0;
            for (int i = 0; i < arr.length; i++) {
                if (k == count) {
                    if (arr[i] == 1) {
                        ans[ansidx++] = i - 1;
                    } else {
                        ans[ansidx++] = i;
                    }
                    ++idxzc;
                    k = 0;
                }
                if (arr[i] == 1) {
                    k++;
                } else {
                    if (k>0) {
                        zerocount[idxzc]++;
                    }
                }
            }
            if (zerocount[0] == zerocount[1] && zerocount[1] == zerocount[2]) {
                return ans;
            }
        }
        return ans;
    }

    public static int[] threeEqualParts2(int[] arr) {
        int n = 0;
        int ans[] = new int[]{-1, -1};
        int ansidx = 1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                n++;
            }
        }
        if (n % 3 == 0) {
            int k = n / 3;
            int num[] = new int[3];
            int numidx = 0;
            StringBuilder sb = new StringBuilder();
            int ki = 0;
            for (int i = arr.length - 1; i >= 0; i--) {
                if (ki == k) {
                    if (arr[i] == 1) {
                        num[numidx++] = Integer.parseInt(sb.reverse().toString(), 2);
                        sb = new StringBuilder();
                        ans[ansidx--] = i + 1;
                        ki = 0;
                    }
                }
                if (arr[i] == 1) {
                    ki++;
                }
                sb.append(arr[i]);
                if (i == 0) {
                    num[numidx++] = Integer.parseInt(sb.reverse().toString(), 2);
                }
            }
            if (num[0] == num[1] && num[1] == num[2]) {
                ans[0]--;
                return ans;
            }
        }
        return ans;
    }


}
