package august.daily;


public class Race2003 {

    public static void main(String[] args) {
        int [][] shift = new int[][]{{0,1,0},{1,2,1},{0,2,1}};
        System.out.println(shiftingLetters("abc", shift));
    }

    public static String shiftingLetters(String s, int[][] shifts) {
        char arr[] = s.toCharArray();
        for (int i = 0; i < shifts.length; i++) {
            int st = shifts[i][0];
            int ed = shifts[i][1];
            for (int k = st; k <= ed; k++) {
                if (shifts[i][2] == 0) {
                    arr[k] = preLetter(arr[k]);
                } else {
                    arr[k] = nextLetter(arr[k]);
                }
            }
        }
        return String.valueOf(arr);
    }

    public static char nextLetter(char c) {
        if (c == 'z') {
            return 'a';
        } else {
            return (char) (c + 1);
        }
    }

    public static char preLetter(char c) {
        if (c == 'a') {
            return 'z';
        } else {
            return (char) (c - 1);
        }
    }

}
