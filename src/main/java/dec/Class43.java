package dec;



public class Class43 {

    public static void main(String[] args) {
        System.out.println(multiply4("123456789", "987654321"));
    }

    public static String multiply4(String nums1, String nums2) {
        if (nums1.equals("0") || nums2.equals("0")) return "0";
        int n1 = nums1.length(), n2 = nums2.length();
        int ans[] = new int[n1 + n2];
        char[] arr1 = nums1.toCharArray();
        char[] arr2 = nums2.toCharArray();
        for (int i = n2 - 1; i >= 0; i--) {
            for (int j = n1 - 1; j >= 0; j--) {
                ans[i + j + 1] += (arr2[i] - '0') * (arr1[j] - '0');
            }
        }
        for (int i = ans.length - 1; i > 0; i--) {
            ans[i - 1] += ans[i] / 10;
            ans[i] = ans[i] % 10;
        }
        int idx = ans[0] == 0 ? 1 : 0;
        StringBuilder sb = new StringBuilder();
        while (idx < ans.length)
            sb.append(ans[idx++]);
        return sb.toString();
    }

    public static String multiply3(String nums1, String nums2) {
        if(nums1.equals("0") || nums2.equals("0")) {
            return "0";
        }
        int m = nums1.length();
        int n = nums2.length();
        int[] arr = new int[m + n];
        for(int i=m-1; i>=0; i--) {
            int num1 = nums1.charAt(i) - '0';
            for(int j=n-1; j>=0; j--) {
                int num2 = nums2.charAt(j) - '0';
                arr[i+j+1] += num1 * num2;
            }
        }
        int carry = 0;
        for(int i=m+n-1; i>=0; i--) {
            int sum = carry + arr[i];
            carry = sum / 10;
            arr[i] = sum % 10;
        }
        int idx = arr[0] == 0 ? 1 : 0;
        StringBuilder sb = new StringBuilder();
        for(int i=idx; i<m+n; i++) {
            sb.append(arr[i]);
        }
        return sb.toString();
    }

    public static String multiply2(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int n1 = num1.length(), n2 = num2.length();
        StringBuilder ans = new StringBuilder();
        char arr1[] = num1.toCharArray();
        char arr2[] = num2.toCharArray();
        String []strs = new String[n2];
        int maxLen = 0;
        for (int j = n2 - 1; j >= 0; j--) {
            StringBuilder sb = new StringBuilder();
            int jin = 0;
            for (int i = n1 - 1; i >= 0; i--) {
                int k = arr1[i] - '0';
                int m = arr2[j] - '0';
                int s = k * m;
                s += jin;
                if (s > 9 && i > 0) {
                    jin = s/10;
                    sb.append(s % 10);
                } else {
                    sb.append(new StringBuilder().append(s).reverse());
                    jin = 0;
                }
            }
            sb.reverse().append("0".repeat(n2 - j - 1));
            strs[n2 - j - 1] = sb.toString();
            maxLen = Math.max(maxLen, sb.length());
        }
        for (int i = 0; i < n2; i++) {
            strs[i] = "0".repeat(maxLen - strs[i].length()) + strs[i];
        }
        int jin = 0;
        for (int i = maxLen - 1; i >= 0; i--) {
            int sum = 0;
            for (int j = 0; j < n2; j++) {
                sum += strs[j].charAt(i) - '0';
            }
            sum += jin;
            if (sum > 9 && i > 0) {
                jin = sum / 10;
                ans.append(sum % 10);
            } else {
                ans.append(new StringBuilder().append(sum).reverse());
                jin = 0;
            }
        }
        return ans.reverse().toString();
    }

    public static String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int n1 = num1.length(), n2 = num2.length();
        long ans1 = 0L, ans2 = 0L;
        for (int i = 0; i < n1 ; i++) {
            ans1 += (num1.charAt(i) - '0') * Math.pow(10, n1 - i - 1);
        }
        for (int i = 0; i < n2 ; i++) {
            ans2 += (num2.charAt(i) - '0') * Math.pow(10, n2 - i - 1);
        }
        return String.valueOf(ans1 * ans2);
    }
}
