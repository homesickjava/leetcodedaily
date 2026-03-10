package oct.future;

public class MontyHall {


    /**
     * Implement the method ‘level 1 stay’ which will be called twice for
     * each round:   The first time the variable ‘revealed’ will be –1 (no
     * door revealed yet) and the method should return the chosen door; 0 for
     * door A, 1 for door B and 2 for door C. The second time ‘revealed’ will
     * be 0, 1 or 2, indicating which door has been opened to show a goat. To
     * pass, you should return the same door as in the previous call, as this
     * is the Stay strategy. Note that your code must remember the original
     * choice of door as this is not passed as a parameter.
     */
    public int level1Stay(int revealed) {
        if (revealed == -1) {
            double random = Math.random();
            int i = (int)(random*100);
            return level1Stay(i % 3);
        } else {
            return revealed;
        }
    }

    /**
     * Implement the method ‘level 2 swicth’ which will be called twice for
     * each round:   The first time the variable ‘revealed’ will be –1 (no
     * door revealed yet) and the method should return the chosen door; 0 for
     * door A, 1 for door B and 2 for door C.   The second time ‘revealed’
     * will be 0, 1 or 2, indicating which door has been opened to show a
     * goat. To pass, you should return a different door from the previous
     * call, as this is the Switch strategy. Note that your code must
     * remember the original choice of door as this is not passed as a
     * parameter.
     */
    public int level2Switch(int revealed) {
        if (revealed == -1) {
            double random = Math.random();
            int i = (int)(random*100);
            return level2Switch(i % 3);
        } else {
            return revealed == 2 ? 0 : revealed + 1;
        }
    }

    /**
     * For level 3 you will be able to use the previous methods, ‘level 1
     * stay’ and ‘level 2 switch’. The method ‘level 3 monte carlo’ will be
     * called for 2000 rounds (4000 times). The following conditions must be
     * met to pass:   For the first 1000 rounds the Stay strategy should be
     * used (exactly like the method ‘level 1 stay’)   For the remaining 1000
     * rounds the Switch strategy should be used (exactly like the method
     * ‘level 2 switch’)
     */
    public int level3MonteCarlo(int revealed) {
        for (int i = 0; i < 2000; i++) {
            if (i < 1000) {
                level1Stay(revealed);
            } else {
                level2Switch(revealed);
            }
        }
        return revealed;
    }


}
