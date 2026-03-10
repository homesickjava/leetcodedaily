package oct;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Race10151 {

    public static void main(String[] args) {
        System.out.println(countTime("??:19"));
    }

    public static int countTime(String time) {
        if (time.indexOf("?") < 0) {
            return 1;
        }
        String times[] = time.split(":");
        int hour = 1;
        if (times[0].equals("??")) {
            hour = 24;
        }
        int minute = 1;
        if (times[1].equals("??")) {
            minute = 60;
        }
        List<Integer> idxlist = new ArrayList<>();
        for (int i = 0; i < time.length(); i++) {
            if (time.charAt(i) == '?') {
                idxlist.add(i);
            }
        }
        if (idxlist.size() == 4) {
            return 1440;
        } else {
            Map<Integer, Integer> map = new HashMap<>();
            map.put(0, 2);
            map.put(1, 10);
            map.put(3, 6);
            map.put(4, 10);
            char c = time.charAt(1);
            if (c != '?') {
                int k = Integer.parseInt(String.valueOf(c));
                if (k <= 3) {
                    map.put(0, 3);
                }
            }
            char h = time.charAt(0);
            if (h != '?') {
                int hou = Integer.parseInt(String.valueOf(h));
                if (hou == 2) {
                    map.put(1, 4);
                }
            }
            if (hour != 1) {
                for (int i = 0; i < 2; i++) {
                    if (times[1].charAt(i) == '?') {
                        return hour * map.get(i+3);
                    }
                }
                return hour;
            } else if (minute != 1) {
                for (int i = 0; i < 2; i++) {
                    if (times[0].charAt(i) == '?') {
                        return minute * map.get(i);
                    }
                }
                return minute;
            } else {
                int sum = 1;
                for (int i = 0; i <= 4; i++) {
                    if (i != 2 && time.charAt(i) == '?') {
                        sum *= map.get(i);
                    }
                }
                return sum;
            }
        }
    }



}
