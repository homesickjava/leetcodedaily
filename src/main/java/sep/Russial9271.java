package sep;

public class Russial9271 {

    public static void main(String[] args) {
        System.out.println(level1Stay(-1));
        System.out.println(level2Switch(-1));
    }

    public static int level1Stay(int revealed) {
        if (revealed == -1) {
            double random = Math.random();
            int i = (int)(random*100);
            return level1Stay(i % 3);
        } else {
            return revealed;
        }
    }

    public static int level2Switch(int revealed) {
        if (revealed == -1) {
            double random = Math.random();
            int i = (int)(random*100);
            return level2Switch(i % 3);
        } else {
            return revealed == 2 ? 0 : revealed + 1;
        }
    }

    public static int level3MonteCarlo(int revealed) {
        for (int i = 0; i < 4000; i++) {
            if (i < 2000) {
                level1Stay(revealed);
            } else {
                level2Switch(revealed);
            }
        }
        return -2;
    }
}
