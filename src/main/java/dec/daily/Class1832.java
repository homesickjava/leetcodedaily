package dec.daily;

public class Class1832 {

    public static void main(String[] args) {
        System.out.println(checkIfPangram("thequickbrownfoxjumpsoverthelazydog"));
    }

    public static boolean checkIfPangram(String sentence) {
        int n = sentence.length();
        if (n < 26) return false;
        for (int i = 0; i < 26; i++) {
            if (!sentence.contains(String.valueOf((char)('a' + i)))) return false;
        }
        return true;
    }

}
