package nov;

public class Class2193 {

    public int minMovesToMakePalindrome(String s) {
        int ans = 0;
        char arr[] = s.toCharArray();
        int n = arr.length;
        int [][]dp = new int[n][n];
        int i = 0, j = n - 1;
        for (;i <= j;) {
            if (arr[i] != arr[j]) {
                i++;
            }
        }
        return ans;
    }


}
