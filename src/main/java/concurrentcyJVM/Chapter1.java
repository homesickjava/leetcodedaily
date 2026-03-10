package concurrentcyJVM;

import java.util.concurrent.atomic.AtomicInteger;

public class Chapter1 {

    /** 1
    static AtomicInteger n = new AtomicInteger(0);
    static int i = -1;

    public static void main(String[] args) {
        while (!n.compareAndSet(0, 1)) {
            i = n.get();
            System.out.println("i = " + i);
        }
    }
     */

    static long n = 0l;
    static class WriteLong implements Runnable {
        private long to = 0;
        public WriteLong(long i) {
            this.to = i;
        }
        @Override
        public void run() {
            while (true) {
                Chapter1.n = to;
                Thread.yield();
            }
        }
    }

    static class ReadLong implements Runnable {
        @Override
        public void run() {
            while (Chapter1.n != -111l && Chapter1.n != 444 && Chapter1.n != 999 && Chapter1.n != -123) {
                System.out.println(Chapter1.n);
                Thread.yield();
            }
        }
    }

    public static void main(String[] args) {
        new Thread(new WriteLong(-111)).start();
        new Thread(new WriteLong(444)).start();
        new Thread(new WriteLong(999)).start();
        new Thread(new WriteLong(-123)).start();
        new Thread(new ReadLong()).start();
    }

}
