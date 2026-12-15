package com.thainguyen.app.model;

import com.thainguyen.app.record.Order;
import java.util.*;

public class PriorityStrategy implements PickStrategy{
    @Override
    public List<Order> sequence(List<Order> orders) {
        List<Order> copy = new ArrayList<>(orders);
        copy.sort(null); // natural priority in Order
        return copy;
    }
}
