package dec.daily;

import java.util.Arrays;

public class Class2037 {

    public static void main(String[] args) {
        int seats[] = new int[]{3,1,5};
        int students[] = new int[]{2,7,4};
        System.out.println(minMovesToSeat(seats, students));
    }

    public static int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int res = 0;
        for (int i = 0; i < seats.length; i++) {
            res += Math.abs(students[i] - seats[i]);
        }
        return res;
    }

}
