package com.thainguyen.app.model;

import com.thainguyen.app.record.Order;
import java.util.*;

public class FifoStrategy implements PickStrategy{
    @Override public List<Order> sequence(List<Order> orders) {
        List<Order> copy = new ArrayList<>(orders);
        // copy.sort((a, b) -> a.compareTo(b)); // NOT the same thing as below
        copy.sort(Comparator.comparingInt(Order::id)); // ascending id order (oldest order first)
        return copy;
    }
}
