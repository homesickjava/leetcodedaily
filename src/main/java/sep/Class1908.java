package sep;

public class Class1908 {

    public static void main(String[] args) {
        int[] piles = new int[]{1,2,3};
        System.out.println(nimGame(piles));
    }

    public static boolean nimGame(int[] piles) {
        if (piles.length == 1) {
            return true;
        }
        int k = piles[0];
        for (int i = 1; i < piles.length; i++) {
            k = k ^ piles[i];
        }
        return k != 0;
    }

}
