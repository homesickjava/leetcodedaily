package sep;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Race9251 {

    public static void main(String[] args) {
        Race9251 obj = new Race9251();
        String names[] = new String[]{"Alice","Bob","Bob"};
        int height[] = new int[]{155,185,150};
        String ans[] = obj.sortPeople(names, height);
        for (String s : ans)
            System.out.println(s);
    }

    public String[] sortPeople(String[] names, int[] heights) {
        String ans[] = new String[names.length];
        MyPerson[] pers = new MyPerson[names.length];
        for (int i = 0; i < names.length; i++) {
            MyPerson p = new MyPerson(names[i], heights[i]);
            pers[i] = p;
        }
        Arrays.sort(pers, new MyComparator());
        for (int i = 0; i < pers.length; i++) {
            ans[i] = pers[i].name;
        }
        return ans;
    }

}

class MyPerson {
    public String name;
    public int height;
    public MyPerson(String name, int height) {
        this.name = name;
        this.height = height;
    }
}

class MyComparator implements Comparator<MyPerson> {
    @Override
    public int compare(MyPerson o1, MyPerson o2) {
        return o2.height - o1.height;
    }
}

