package july.race;

import java.util.HashMap;
import java.util.Map;

public class Race {

    public static void main(String[] args) {
        System.out.println(canChange("_LL__R__R_", "L___L___RR"));
    }

    public static boolean canChange(String start, String target) {
        if (start.equals(target))
            return true;
        String s1 = start.replaceAll("_", "");
        String s2 = target.replaceAll("_", "");
        if (!s1.equals(s2)) {
            return false;
        }
        if (start.charAt(0) == '_' && start.charAt(1) == 'R' && target.charAt(0) == 'R' && target.charAt(1) == '_') {
            return false;
        }
        if (start.charAt(1) == '_' && start.charAt(0) == 'L' && target.charAt(1) == 'L' && target.charAt(0) == '_') {
            return false;
        }
        if (start.lastIndexOf('L') < target.lastIndexOf('L')  ||
                start.indexOf('R') > target.indexOf('R')) {
            return  false;
        }
        return true;
    }

}
