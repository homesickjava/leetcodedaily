package lc202408.ximenzi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DataHandler {

    List<Data> list = new ArrayList<>();

    public void addData(Data data) {
        list.add(data);
    }

    public List searchData(Object keyword) {
        return list.stream().filter(data -> {
            if (data.value instanceof String && keyword instanceof String) {
                return ((String) data.value).contains((String)keyword);
            }
            if (data.value instanceof Integer && keyword instanceof Integer) {
                return ((Integer) data.value).equals((Integer) keyword);
            }
            return false;
        }).collect(Collectors.toList());
    }
}


class Data<T> {
    T value;

    Data(T value) {
        this.value = value;
    }
}