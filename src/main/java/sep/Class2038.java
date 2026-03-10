package sep;

public class Class2038 {

    public static void main(String[] args) {
        System.out.println(winnerOfGame("BBBAAAABB"));
    }

    public static boolean winnerOfGame(String colors) {
        int acount = 0;
        int bcount = 0;
        int anum = 0;
        int bnum = 0;
        char c = colors.charAt(0);
        for (int i = 1; i < colors.length(); i++) {
            while (c == colors.charAt(i)) {

            }
        }
        return acount > bcount;
    }



}
