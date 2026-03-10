package sep;


public class Guigu2 {

    public static void main(String[] args) {
        int []sales = new int[]{9,9,6,0,6,6,9};
        System.out.println(longestESR(sales));
    }


    public static int longestESR(int[] sales) {
        int n = sales.length;
        int ans = 0;
        int len[] = new int[n];
        int count8[] = new int[n];
        int count[] = new int[n];
        for (int i = 0; i < n; i++) {
            if (sales[i] > 8 || count8[i] > count[i]) {
                int j = i;
                count8[i]++;
                len[i]++;
                j = j - 1;
                while (j >= 0) {
                    if (sales[j] > 8 ) {
                        count8[i]++;
                        len[i]++;
                    } else {
                        count[i]++;
                        if (count[i] > count8[i]) {
                            len[i]--;
                            break;
                        }
                        if (count8[i] >= count[i]) {
                            len[i]++;
                        } else {
                            break;
                        }
                    }
                    --j;
                }

                int k = i;
                k = k + 1;
                while (k < n) {
                    if (sales[k] > 8 ) {
                        count8[i]++;
                        len[i]++;
                    } else {
                        count[i]++;
                        if (count8[i] >= count[i]) {
                            len[i]++;
                        } else {
                            break;
                        }
                    }
                    ++k;
                }
                ans = Math.max(ans, len[i]);
                if (count8[i] == count[i]) {
                    ans--;
                }
            }
        }
        return ans;
    }

}

