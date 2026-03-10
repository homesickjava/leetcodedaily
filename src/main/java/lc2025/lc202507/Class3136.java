package lc2025.lc202507;

public class Class3136 {

    public static void main(String[] args) {
        System.out.println(isValid("234Adas"));
    }

    public static boolean isValid(String word) {  
        if(word.length()<3){
            return false;
        }
        boolean []bf = new boolean[2];
        char[] arr = word.toCharArray();
        for (char c : arr) {
            if (Character.isAlphabetic(c)) {
                c = Character.toLowerCase(c);
                bf[0] = bf[c == 'a' || c == 'e' ||c == 'i' ||
                        c == 'o' ||c == 'u' ? 0 : 1] = true;
            } else if (!Character.isDigit(c)) return false;
        }
        return bf[0] && bf[1];
    }
}
