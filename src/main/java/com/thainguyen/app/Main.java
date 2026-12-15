package com.thainguyen.app;

import com.thainguyen.app.model.*;
// import com.thainguyen.app.model.Inventory;
import com.thainguyen.app.record.*;
import java.util.*;
import java.math.BigDecimal;

public class Main {
    /**
     * Prints a label, then the list of provided orders in a given order-strategu.
     * @param label the label to add to the print statement
     * @param strategy the sort/order strategy
     * @param orders the list of orders
     */
    static void release(String label, PickStrategy strategy, List<Order> orders) {
        List<Order> sortedOrders = strategy.sequence(orders);
        List<Integer> ids = sortedOrders.stream()
            .map(Order::id).toList();
        System.out.println("%s: %s".formatted(label, ids));
    }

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
        System.out.println("peek at priority queue (Bob): " + p.peek()); // Bob
        // StringBuilder sb = new StringBuilder();
        StringJoiner sj = new StringJoiner(" -> ");
        while (!p.isEmpty()) { 
            // sb.append(p.poll().id()).append(" -> "); 
            sj.add(String.valueOf(p.poll().id()));
        }

        // System.out.println("Most urgent to Least urgent: " + sb.toString());
        System.out.println("Most urgent to Least urgent: " + sj.toString() + "\n");
        System.out.println("================================================\n");

        List<StorageLocation> locations = List.of(
            new Bin("A-01"),
            new PalletRack("R-10")
        );
        for (StorageLocation l : locations) {
            boolean canHold200 = l.canHold(200);
            System.out.println("Can %s hold 200? %B".formatted(l.code(), canHold200));
            System.out.println("capacity = " + l.capacity());
            if (canHold200) { 
                l.store(200); 
            }
            System.out.println(l.toString() + "\n");
        }

        release("FIFO", new FifoStrategy(), new ArrayList<Order>(q));
        release("Priority", new PriorityStrategy(), new ArrayList<Order>(q));
        release("By customer, Z to A", (os) -> {
            return os.stream().sorted(Comparator.comparing(Order::customer).reversed()).toList();
        }, new ArrayList<Order>(q));

        
    }
}