package j202308.hwod;

public class Class2240 {

    public static void main(String[] args) {
        System.out.println(waysToBuyPensPencils2(20, 10, 5));
    }

    public static long waysToBuyPensPencils(int total, int cost1, int cost2) {
        long ans = 0l;
        int count1 = total / cost1, count2 = total / cost2;
        for (int i = 0; i <= count1; i++) {
            for (int j = 0; j <= count2; j++) {
                if (cost1 * i + cost2 * j <= total) {
                    ans++;
                }
            }
        }
        return ans;
    }


    public static long waysToBuyPensPencils2(int total, int cost1, int cost2) {
        if (cost1 > cost2)
            return waysToBuyPensPencils2(total, cost2, cost1);
        long ans = 0, n = 0;
        while (n * cost1 <= total ) {
            ans += 1 + (total - n * cost1) / cost2;
            n++;
        }
        return ans;
    }

    public static long waysToBuyPensPencils3(int total, int cost1, int cost2) {
        return 0l;
    }



}
