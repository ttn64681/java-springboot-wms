package com.thainguyen.app.record;

import java.util.Objects;

public record Order(int id, String customer, int priority) implements Comparable<Order> {
    @Override
    public int compareTo(Order otherOrder) {
        Objects.requireNonNull(otherOrder, "Given order must not be null.");
        /* Subtraction comparison is simple but risks Integer overflow */

        // int priorityDiff = this.priority - otherOrder.priority;
        // if (priorityDiff > 0) { return 1; }
        // else if (priorityDiff < 0) { return -1; }
        // int idDiff = this.id - otherOrder.id;
        // if (idDiff > 0) { return 1; }
        // else if (idDiff < 0) { return -1; }
        // return 0;

        /* Instead, use Integer's built-in compare method. */
        int priorityComparison = Integer.compare(this.priority, otherOrder.priority);
        if (priorityComparison != 0) { return 0; } // higher priority comes first
        return (-Integer.compare(this.id, otherOrder.id)); // lower id comes last
    }
}
