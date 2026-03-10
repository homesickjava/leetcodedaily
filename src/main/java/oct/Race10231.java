package oct;

public class Race10231 {

    public static void main(String[] args) {
        String event1[] = new String[]{"16:53","19:00"};
        String event2[] = new String[]{"10:33","18:15"};
        System.out.println(haveConflict(event1, event2));
    }

    public static boolean haveConflict(String[] event1, String[] event2) {
        boolean f = false;
        if ((getTime(event2[0]) >= getTime(event1[0]) && getTime(event2[0]) <= getTime(event1[1])) ||
                (getTime(event2[1]) >= getTime(event1[0]) && getTime(event2[1]) <= getTime(event1[1])) ||
                (getTime(event1[0]) >= getTime(event2[0]) && getTime(event1[0]) <= getTime(event2[1])) ||
                (getTime(event1[1]) >= getTime(event2[0]) && getTime(event1[1]) <= getTime(event2[1]))){
            return true;
        }
        return f;
    }

    public static int getTime(String sTime) {
        String tims[] = sTime.split(":");
        String shour = tims[0];
        String minit = tims[1];
        int time = Integer.parseInt(shour) * 60 + Integer.parseInt(minit);
        return time;
    }

}
