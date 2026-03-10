package nov;

public class Class1732 {

    public static void main(String[] args) {
        int gain[] = new int[]{44,32,-9,52,23,-50,50,33,-84,47,-14,84,36,-62,37,81,-36,-85,-39,67,-63,64,-47,95,91,-40,65,67,92,-28,97,100,81};
        System.out.println(largestAltitude(gain));
    }

    public static int largestAltitude(int[] gain) {
        int n = gain.length;
        int max[] = new int[n + 1];
        int ans = max[0];
        for (int i = 1; i <= n; i++) {
            max[i] = max[i - 1] + gain[i - 1];
            ans = Math.max(ans, max[i]);
        }
        return ans;
    }


}
