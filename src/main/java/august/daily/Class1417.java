package august.daily;

public class Class1417 {

    public static void main(String[] args) {
        System.out.println(reformat("leetcode"));
    }

    public static String reformat(String s) {
        char arr[] = s.toCharArray();
        int digitn = 0;
        for (Character c : arr) {
            if (Character.isDigit(c)) {
                digitn++;
            }
        }
        int lettern = arr.length - digitn;
        if (Math.abs(lettern - digitn) > 1) {
            return "";
        }
        boolean flag = digitn > lettern;
        for (int i = 0, j = 1; i < arr.length; i+=2) {
            if (Character.isDigit(arr[i]) != flag) {
                while (Character.isDigit(arr[j]) != flag) {
                    j += 2;
                }
                swap(arr, i, j);
            }
        }
        return String.valueOf(arr);
    }

    public static void swap(char arr[], int i, int j) {
        char c = arr[i];
        arr[i] = arr[j];
        arr[j] = c;
    }

    public static String reformat2(String s) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int count1 = 0, count2 = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                sb1.append(s.charAt(i));
                count1++;
            }
            else {
                sb2.append(s.charAt(i));
                count2++;
            }
        }
        if (Math.abs(count1 - count2) > 1) {
            return "";
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (count1 > count2) {
                if (i % 2  == 0)
                    ans.append(sb1.charAt(i/2));
                else
                    ans.append(sb2.charAt(i/2));
            } else {
                if (i % 2  == 0)
                    ans.append(sb2.charAt(i/2));
                else
                    ans.append(sb1.charAt(i/2));
            }
        }
        return ans.toString();
    }



}
