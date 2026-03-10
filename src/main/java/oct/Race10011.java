package oct;

public class Race10011 {

    public static void main(String[] args) {
        System.out.println(equalFrequency("ddaccb"));
    }

    public static boolean equalFrequency(String word) {
        char arr[] = word.toCharArray();
        int []count = new int[26];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i] - 'a']++;
        }
        return false;
    }

}

