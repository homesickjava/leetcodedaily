package sep;

import java.util.Arrays;

public class Class707 {


    class MyLinkedList {

        private int head;
        private int tail;
        private int size;
        private int[] arr;

        public MyLinkedList() {
            size = 1000;
            head = 0;
            tail = 0;
            arr = new int[size];
            Arrays.fill(arr, -1);
        }

        public int get(int index) {
            if (index < head && index > tail) {
                return -1;
            } else {
                return arr[index];
            }
        }

        public void addAtHead(int val) {

        }

        public void addAtTail(int val) {

        }

        public void addAtIndex(int index, int val) {

        }

        public void deleteAtIndex(int index) {

        }
    }

}
