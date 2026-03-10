package oct;

public class Class754 {

    public int reachNumber(int target) {
        target = Math.abs(target);
        int s = 0, n = 0;
        while (s < target || (s - target) % 2 == 1) {
            s += ++n;
        }
        return n;
    }

    int total = 0;
    public void process(int target, int start, int step) {
        if (start >= Integer.MAX_VALUE) {
            return;
        }
        if (start == target) {
            total =  step;
        }
        process(target, start + step, ++step);
        process(target, start - step, ++step);
    }

}
