package august.daily;

public class Race2001 {

    public static void main(String[] args) {
        Race2001 obj = new Race2001();
        System.out.println(obj.minimumRecolors("BWWWBB", 6));
    }

    public int minimumRecolors(String blocks, int k) {
        char arr[] = blocks.toCharArray();
        return process(arr, k);
    }

    int res = Integer.MAX_VALUE;
    public int process (char arr[], int k) {
        int num = 0;
        for (int i = 0; i <= arr.length - k; i++) {
            int j = i;
            num = 0;
            int ans = 0;
            while (num < k & j < arr.length) {
                if (arr[j++] == 'W') {
                    ans++;
                    num++;
                } else {
                    num++;
                }
            }
            res = Math.min(ans, res);
        }
        return res;
    }

}
