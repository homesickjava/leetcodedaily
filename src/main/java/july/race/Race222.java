package july.race;

import java.util.Arrays;

public class Race222 {

    public static void main(String[] args) {
        int []grades = new int[]{47,2,16,17,41,4,38,23,47};//{2,31,41,31,36,46,33,45,47,8,31,6,12,12,15,35};
        System.out.println(maximumGroups(grades));
    }

    public static int maximumGroups(int[] grades) {
        Arrays.sort(grades);
        int n = grades.length;
        int group = 1;
        while (n > 0) {
            n -= group;
            if (n > 0 && n > group)
                group++;
            else
                break;
        }
        return group;
    }


}
