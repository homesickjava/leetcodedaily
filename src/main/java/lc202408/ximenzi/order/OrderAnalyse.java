package lc202408.ximenzi.order;


import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.*;

public class OrderAnalyse {

    Map<String, Integer> ordermap = null;
    Map<String, Double> consumemap = null;

    public Map<String, Integer> countOrdersPerUser(List<Order> orders) {
        return orders.stream().collect(Collectors.groupingBy(Order::getUserId, Collectors.summingInt(e -> 1)));
    }

    public Map<String, Double> totalAmountPerUser(List<Order> orders) {
        return orders.stream().collect(Collectors.groupingBy(Order::getUserId, Collectors.summingDouble(Order::getAmount)));
    }

    public String findHighestSpendingUser(List<Order> orders) {
        return totalAmountPerUser(orders).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public String findMostActiveUser(List<Order> orders) {
        return countOrdersPerUser(orders).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public List<Order> getOrdersOfUser(List<Order> orders, String userId) {
        return orders.stream().filter(order -> order.getOrderId().equals(userId))
                .collect(Collectors.toList());
    }
}

