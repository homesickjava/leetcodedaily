package lc2025.lc202501;

import java.util.Map;

public class ATM {

    public static void main(String[] args) {

    }

    Map<Integer, Integer> map;
    int N = 5;
    int mon[] = new int[]{20,50,100,200,500};
    int store[];

    public ATM() {
        store = new int[N];
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < N; i++) {
            store[i] += banknotesCount[i];
        }
    }

    public int[] withdraw2(int amount) {
        return withdraw(amount);
    }

    int ans[] = new int[N];
    int fail[] = new int[]{-1};
    public int[] withdraw(int amount) {
        //如果都没钱了，返回fail
        int andcal = 0;
        for (int i = 0; i < N; i++) {
            andcal |= store[i];
        }
        if (andcal == 0) return fail;
        //-----
        //如果不是10的倍数，返回fail
        if (amount % 10 == 0) {
            return fail;
        }
        //------
        //计算
        for (int i = N; i >= 0; i--) {
            if (store[i] > 0 && amount >= mon[i]) {
                if (amount == mon[i]) {
                    ans[i] += 1;
                    return ans;
                } else {
                    ans[i] += 1;
                    store[i]--;
                    dp(amount - mon[i], i + 1);
                }
            }
        }
        //-----
        return ans;
    }

    public int[] dp(int rest, int k) {
        if (rest == 0) return fail;
        for (int i = k; i >= 0; i--) {
            if (store[i] > 0 && rest >= mon[k]) {

            }
        }
        return fail;
    }
}
