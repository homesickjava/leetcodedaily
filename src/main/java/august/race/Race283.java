package august.race;


public class Race283 {

    public static void main(String[] args) {
        String[] g = new String[]{"G","P","GP","GG"};
        int[] t = new int[]{2,4,3};
        System.out.println(garbageCollection(g, t));
    }

    public static int garbageCollection(String[] garbage, int[] travel) {
        int M = 0, P = 0, G = 0, count = 0;
        for (int i = travel.length; i >= 0; i--) {
            count += garbage[i].length() + (i < travel.length ? (M + P + G) * travel[i] : 0);
            M |= garbage[i].contains("M") ? 1 : 0;
            P |= garbage[i].contains("P") ? 1 : 0;
            G |= garbage[i].contains("G") ? 1 : 0;
        }
        return count;
    }

}
