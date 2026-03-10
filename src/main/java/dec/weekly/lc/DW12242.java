package dec.weekly.lc;

import java.util.*;

public class DW12242 {

    public static void main(String[] args) {
        String []positive_feedback = new String[]{"utqjmq","f","phss","gbuq","qutww","irwkmv","kdr","cb"};
        String []negative_feedback = new String[]{"tccrt","xyvvvjhf","igkhpx","l","hqdhsc","nrgfoaje","pwp","xgnrgm"};
        String []report = new String[]{"idkcqa cb evdotmzx phss l xyvvvjhf l ccfa kdr l","jtswrxt lwj gryuxwdk fodazsucff pwp f tccrt qutww irwkmv lzohrrfahd","l f cb gornnntm tccrt xgnrgm gexhslh hqdhsc gbuq igkhpx","f igkhpx irwkmv fmvomibc estombev irwkmv xyvvvjhf irwkmv gbuq irwkmv"};
        int []student_id = new int[]{880134715,923494207,595896825,62500464};
        List<Integer> ans = topStudents(positive_feedback, negative_feedback, report, student_id, 3);
        for (int k : ans)
            System.out.println(k);
    }

    public static List<Integer> topStudents(String[] positive_feedback, String[] negative_feedback,
                                     String[] report, int[] student_id, int k) {
        Set<String> positive = new HashSet<>();
        Set<String> negative = new HashSet<>();
        for (String s : positive_feedback) positive.add(s);
        for (String s : negative_feedback) negative.add(s);
        Map<Integer, Integer> map = new HashMap<>();
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) ->
                b[1] == a[1] ? a[0] - b[0] : b[1] - a[1]);
        for (int i = 0; i < report.length; i++) {
            String s = report[i];
            String[] s1 = s.split(" ");
            for (String word : s1) {
                if (positive.contains(word)) {
                    map.put(student_id[i], map.getOrDefault(student_id[i], 0) + 3);
                }
                else if (negative.contains(word)){
                    map.put(student_id[i], map.getOrDefault(student_id[i], 0) - 1);
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            queue.add(new int[]{entry.getKey(), entry.getValue()});
        }
        while (!queue.isEmpty() && ans.size() < k) {
            ans.add(queue.poll()[0]);
        }
        return ans;
    }

}
