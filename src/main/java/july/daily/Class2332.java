package july.daily;

import java.util.PriorityQueue;

public class Class2332 {

    public static void main(String[] args) {
        int buses[] = new int[]{20,30,10};
        int pass[] = new int[]{19,13,26,4,25,11,21};
//        int buses[] = new int[]{2};
//        int pass[] = new int[]{2};
        int capacity = 2;
        System.out.println(latestTimeCatchTheBus(buses, pass, capacity));
    }

    public static int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        PriorityQueue<Integer> busq = new PriorityQueue<>();
        PriorityQueue<Integer> pasq = new PriorityQueue<>();
        PriorityQueue<Integer> pasq2 = new PriorityQueue<>();
        for (int i = 0; i < buses.length; i++) {
            busq.add(buses[i]);
        }
        for (int i = 0; i < passengers.length; i++) {
            pasq.add(passengers[i]);
            pasq2.add(passengers[i]);
        }
        int oldpas = Integer.MIN_VALUE;
        int oldbus = Integer.MIN_VALUE;
        int num = 0;
        outer:
        while (!busq.isEmpty()) {
            int bus = busq.poll();
            while (!pasq.isEmpty()) {
                int pass;
                if (oldpas != Integer.MIN_VALUE) {
                    pass = oldpas;
                    oldpas = Integer.MIN_VALUE;
                } else {
                    pass = pasq.poll();
                }
                num++;
                if (bus < pass) {
                    oldpas = pass;
                    num = 0;
                    continue outer;
                } else {
                    if (num == capacity || (pasq.isEmpty() && busq.isEmpty())) {
                        if (busq.isEmpty()) {
                            oldpas = pass;
                            if (pasq.isEmpty())
                                oldbus = bus;
                        }
                        num = 0;
                        continue outer;
                    }
                    if (num < capacity) {
                        continue;
                    }
                }
            }
        }
        int expect = oldbus;
        if (oldbus != Integer.MIN_VALUE && oldpas < oldbus) {
            while (expect >= oldpas && pasq2.contains(expect)) {
                expect--;
            }
        } else {
            expect = oldpas - 1;
            while (pasq2.contains(expect)) {
                expect--;
            }
        }
        return expect;
    }
}
