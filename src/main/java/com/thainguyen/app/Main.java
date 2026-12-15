package com.thainguyen.app;

import com.thainguyen.app.model.Item;
// import com.thainguyen.app.model.Inventory;
import com.thainguyen.app.record.Order;
import java.util.*;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("================================================");
        Item item1 = new Item("SKU-1", "soap", new BigDecimal("20.00"));
        Item item2 = new Item("SKU-1", "bar of soap", new BigDecimal("29.99"));
        System.out.println(item1.getName());
        System.out.println(item1.getSku());
        System.out.println(item1.getUnitPrice());
        System.out.println(item1.toString());

        System.out.println(item1==item2);
        System.out.println(item1.equals(item2));

        HashSet<Item> hash = new HashSet<>(List.of(item1, item1, item2));
        System.out.println("\n" + hash.toString());

        Item item3 = new Item("SKU-3", "barstool", new BigDecimal("29.99"));
        hash.add(item3);

        try {
            System.out.println("Hash contains item? -> " + hash.contains(item2));
            hash.add(new Item("SKU-4", "plushie", new BigDecimal("-24.99")));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
        
        System.out.println("\nPhew! we're past the try-catch now!\n");
        System.out.println(hash.toString());

        // 1) scan LPN-1, LPN-2, LPN-1 and print "Duplicate scan" for the repeat
        Set<String> scanner = new HashSet<>(List.of(
            "LPN-1",
            "LPN-2",
            "LPN-1"
        ));
        List<String> list = List.of(
            "LPN-2",
            "LPN-3"
        );
        list.forEach((b) -> {
            if (!scanner.add(b)) { System.out.println("Scanner should not have duplicates! -> " + b); } else { System.out.println(b); }
        });

        // 2) free bins A-07, A-02, B-01, A-05; print them in order, the 
        // first free bin at or after A-04, and only aisle A's bins.
        TreeSet<String> bins = new TreeSet<>(Set.of(
            "A-07",
            "A-02",
            "B-01",
            "A-05"
        ));
        bins.forEach(System.out::println);
        System.out.println("celing = " + bins.ceiling("A-04"));
        System.out.println("floor = " + bins.floor("A-04"));
        bins.forEach(b -> { // print only aisle A's bins
            if (b.charAt(0) == 'A') { System.out.println(b); }
        });

        // 3) order lines SKU-300 → 1(qty), SKU-100 → 2, SKU-200 → 4, printed
        // in the order the orders were entered.
        LinkedHashMap<String, Integer> orders = new LinkedHashMap<>();
        List.of(
            Map.entry("SKU-300", 1),
            Map.entry("SKU-100", 2),
            Map.entry("SKU-200", 4)
        ).forEach(e -> orders.put(e.getKey(), e.getValue()));
        System.out.println(orders.toString());

        Order order1 = new Order(10, "Bob", 1);
        Order order2 = new Order(3, "Alice", 2);
        Order order3 = new Order(11, "Bob", 3);
        Order order4 = new Order(11, "Bob", 3);

        // 4) queue 3 items and pick the first one out.
        Deque<Order> q = new ArrayDeque<>(List.of(
            order1,
            order2,
            order3,
            order4
        ));
        System.out.println(q.toString());
        System.out.println(q.poll());
        System.out.println(q.toString() + "\n");

        // 5) create an urgency queue of Orders, handing out the most urgent one always.
        Queue<Order> p = new PriorityQueue<>(q);
        Order first = p.peek();
        // StringBuilder sb = new StringBuilder();
        StringJoiner sj = new StringJoiner(" -> ");
        while (!p.isEmpty()) { 
            // sb.append(p.poll().id()).append(" -> "); 
            sj.add(String.valueOf(p.poll().id()));
        }
        // System.out.println("Most urgent to Least urgent: " + sb.toString());
        System.out.println("Most urgent to Least urgent: " + sj.toString() + "\n");


    }
}