package oct;

import java.util.LinkedList;
import java.util.Queue;

public class Class1700 {

    public static void main(String[] args) {
        int students[] = new int[]{1,1,1,0,0,1};
        int sandwiches[] = new int[]{1,0,0,0,1,1};
        System.out.println(countStudents(students, sandwiches));
    }

    public static int countStudents(int[] students, int[] sandwiches) {
        if (students == null || sandwiches == null || students.length == 0 || sandwiches.length == 0) {
            return 0;
        }
        if (students.length == 1 && students[0] != sandwiches[0]) {
            return 1;
        }
        Queue<Integer> studentQ = new LinkedList<>();
        Queue<Integer> sandwichQ = new LinkedList<>();
        int student1 = 0;
        int sandwich1 = 0;
        for (int i = 0; i < students.length; i++) {
            studentQ.add(students[i]);
            sandwichQ.add(sandwiches[i]);
            if (students[i] == 1) {
                student1++;
            }
            if (sandwiches[i] == 0) {
                sandwich1++;
            }
        }
        if (student1 == sandwich1) {
            return 0;
        }
        int more1 = student1 - sandwich1;
        int rest1 = student1;
        while (!studentQ.isEmpty()) {
            if (studentQ.peek() != sandwichQ.peek()) {
                int i = studentQ.poll();
                studentQ.add(i);
            } else {
                if (studentQ.peek() == 1) {
                    rest1--;
                }
                studentQ.poll();
                sandwichQ.poll();
            }
            if (more1 > 0 && rest1 == more1) {
                if (sandwichQ.peek() == 0) {
                    return studentQ.size();
                }
            }
            if (more1 < 0 && rest1 == 0-more1) {
                if (sandwichQ.peek() == 1) {
                    return studentQ.size();
                }
            }
        }
        return studentQ.size();
    }

}
