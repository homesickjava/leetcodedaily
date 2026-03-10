package lc202404;

import java.util.HashMap;
import java.util.Map;

class MyHashSet {

    Map<Integer, Integer> map = null;
    public MyHashSet() {
        map = new HashMap<>();
    }

    public void add(int key) {
        map.put(key, key);
    }

    public void remove(int key) {
        map.remove(key);
    }

    public boolean contains(int key) {
        return map.containsKey(key);
    }
}
