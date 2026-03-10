package lc2025.lc202509;

public class Class3100 {

    public static void main(String[] args) {
        System.out.println(maxBottlesDrunk(10, 3));
    }

    public static int maxBottlesDrunk(int numBottles, int numExchange) {
        int res = numBottles;
        while (numBottles >= numExchange) {
            numBottles = numBottles - numExchange + 1;
            res++;
            numExchange++;
        }
        return res;
    }
}
