package sep;

import java.util.HashMap;
import java.util.Map;

public class Race9171 {

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int []monday = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        String arriveA[] = arriveAlice.split("-");
        String leaveA[] = leaveAlice.split("-");
        String arriveB[] = arriveBob.split("-");
        String leaveB[] = leaveBob.split("-");
        int startMonA = Integer.parseInt(arriveA[0]);
        int startDayA = Integer.parseInt(arriveA[1]);
        int leaveMonA = Integer.parseInt(leaveA[0]);
        int leaveDayA = Integer.parseInt(leaveA[1]);
        int startMonB = Integer.parseInt(arriveB[0]);
        int startDayB = Integer.parseInt(arriveB[1]);
        int leaveMonB = Integer.parseInt(leaveB[0]);
        int leaveDayB = Integer.parseInt(leaveB[1]);
        if (startMonB > leaveMonA || (startMonB == leaveMonA && startDayB > leaveDayA)) {
            return 0;
        }
        if (startMonA > leaveMonB || (startMonA == leaveMonB && startDayA > leaveDayB)) {
            return 0;
        }
        else if ((startMonB < startMonA || (startMonB == startMonA && startDayB <= startDayA) &&
                (leaveMonB > leaveMonA || (leaveMonB == leaveMonA && leaveDayB >= leaveDayA)))) {

        }
        return 0;
    }



}
