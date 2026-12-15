package com.thainguyen.app.model;

import java.util.List;
import com.thainguyen.app.record.Order;

/**
 * Returns the sequence of provided list of orders, 
 * given the Pick Strategy implementation.
 * 
 * PickStrategy
 */
public interface PickStrategy {
    List<Order> sequence(List<Order> orders);
}


