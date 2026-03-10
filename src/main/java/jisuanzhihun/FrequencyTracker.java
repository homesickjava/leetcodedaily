package jisuanzhihun;

import java.util.*;

class FrequencyTracker {

    public static void main(String[] args) {
        System.out.println(Long.toBinaryString(10l));
        System.out.println(Long.toBinaryString(3l));
        System.out.println(Long.toBinaryString(10l << 32));
        System.out.println(Long.toBinaryString(10l << 32 | 3l));
        System.out.println(10l << 32 | 3l);
        System.out.println(42949672963l & (long) 3);
        FrequencyTracker ft = new FrequencyTracker();
        ft.add(3);
        ft.add(3);
//        System.out.println(ft.hasFrequency(2));
    }

    int []arr = null;
    Map<Integer, Integer> map = new HashMap<>();
    public FrequencyTracker() {
        arr = new int[100000];
    }

    public void add(int number) {
        long n = (long) number << 32 | arr[number];
    }

    public void deleteOne(int number) {
        long n = (long) number << 32 | arr[number];
    }

    public boolean hasFrequency(int frequency) {

        return false;
    }
}

/**
 * Your FrequencyTracker object will be instantiated and called as such:
 * FrequencyTracker obj = new FrequencyTracker();
 * obj.add(number);
 * obj.deleteOne(number);
 * boolean param_3 = obj.hasFrequency(frequency);
 */
