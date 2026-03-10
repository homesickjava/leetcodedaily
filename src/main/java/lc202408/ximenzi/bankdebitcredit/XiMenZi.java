package lc202408.ximenzi.bankdebitcredit;


import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class XiMenZi {

    Map<LocalDateTime, Transfer> transferMap = new ConcurrentHashMap<>();

    public void transfer(Account fromAccount, Account toAccount, double amount) throws InterruptedException {
        while (true) {
            if (fromAccount.getLock().tryLock()) {
                try {
                    if (toAccount.getLock().tryLock()) {
                        try {
                            if (fromAccount.getBalance() < amount) return;
                            fromAccount.debit(amount);
                            toAccount.credit(amount);
                            Transfer trans = new Transfer(fromAccount, toAccount, amount);
                            transferMap.put(trans.getTime(), trans);
                            return;
                        } finally {
                            toAccount.lock.unlock();
                        }
                    }
                } finally {
                    fromAccount.lock.unlock();
                }
            }
        }
    }

    public Map<LocalDateTime, Transfer> getTransferMap() {
        return transferMap;
    }
}

class Transfer {
    private Account fromAccount;
    private Account toAccount;
    private double amount;
    private LocalDateTime time;

    public Transfer(Account fromAccount, Account toAccount, double amount) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.time = LocalDateTime.now();
    }

    public Account getFromAccount() {
        return fromAccount;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTime() {
        return time;
    }
}
