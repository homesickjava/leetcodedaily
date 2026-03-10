package august.daily;

public class Class1422 {

    public static void main(String[] args) {
        Class1422 obj = new Class1422();
        System.out.println(obj.maxScore("011101"));
    }

    public int maxScore(String s) {
        char arr[] = s.toCharArray();
        int total1 = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '1')
                total1 += 1;
        }
        int num0 = arr[0] == '0' ? 1 : 0;
        int num1 = arr[0] == '0' ? 0 : 1;
        return process(arr, 0, num0, total1, 0);
    }

    // 0 1 1 1 0 1
    public int process(char arr[], int i, int num0, int total1, int ans) {
        if (i == arr.length - 1) {
            int num1 = total1 - (i + 1 - num0);
            ans = Math.max(ans, num0 + num1);
            return ans;
        }
        int nextI = ++i;
        ans = Math.max(ans, process(arr, nextI, num0 + (arr[nextI] == 0 ? 1 : 0), total1 - (arr[nextI] == 0 ? 0 : 1), ans));
        return ans;
    }

}
