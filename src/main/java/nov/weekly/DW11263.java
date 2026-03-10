package nov.weekly;

public class DW11263 {

    public static void main(String[] args) {
        System.out.println(bestClosingTime("YYNY"));
    }

    public static int bestClosingTime(String customers) {
        int count = 0, min = 0, result = customers.length();
        for (char c : customers.toCharArray()) {
            count = min += c == 'N' ? 1 : 0;
        }
        for (int i = customers.length() - 1; i >= 0; i--) {
            count += customers.charAt(i) == 'Y' ? 1 : -1;
            min = Math.min(min, count);
            if (count <= min)
                result = i;
        }
        return result;
    }

    public static int bestClosingTime3(String customers) {
        int count = 0, min = 0, result = customers.length();
        for (char c : customers.toCharArray()) {
            min = count += c == 'Y' ? 0 : 1;
        }
        for (int i = customers.length() - 1; i >= 0; i--) {
            if (customers.charAt(i) == 'Y') {
                count += 1;
            } else {
                count += -1;
            }
            min = Math.min(min, count);
            if (count <= min) {
                result = i;
            }
//            result = (count += customers.charAt(i) == 'Y' ? 1 : -1) > (min = Math.min(min, count)) ? result : i;
        }
        return result;
    }

    public static int bestClosingTime2(String customers) {
        if (customers.length() == 1)
            return customers.equals("N") ? 0 : 1;
        int n = customers.length();
        int costs[] = new int[n];
        costs[0] = customers.charAt(0) == 'N' ? 1 : 0;
        for (int i = 1; i < n; i++) {
            costs[i] = costs[i-1] + (customers.charAt(i) == 'N' ? 1 : 0);
        }
        int min = Integer.MAX_VALUE;
        int day = 0;
        for (int i = 0; i < n; i++) {
            if (costs[i] < min) {
                day = i;
                min = costs[i];
            }
        }
        return day;
    }


}
