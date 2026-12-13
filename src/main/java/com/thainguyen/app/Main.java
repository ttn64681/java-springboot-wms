package com.thainguyen.app;

import com.thainguyen.app.model.Item;
import java.util.*;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World.");
        Item item1 = new Item("SKU-1", "soap", new BigDecimal(20.00));
        Item item2 = new Item("SKU-1", "bar of soap", new BigDecimal(29.99));
        System.out.println(item1.getName());
        System.out.println(item1.getSku());
        System.out.println(item1.getUnitPrice());
        System.out.println(item1.toString());

        System.out.println(item1==item2);
        System.out.println(item1.equals(item2));

        HashSet<Item> hash = new HashSet<>(List.of(item1, item1, item2));
        System.out.println("\n" + hash.toString());

        Item item3 = new Item("SKU-3", "barstool", new BigDecimal(29.99));
        hash.add(item3);

        try {
            System.out.println("Hash contains item? -> " + hash.contains(item2));
            hash.add(new Item("SKU-4", "plushie", new BigDecimal(-24.99)));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
        
        System.out.println("\nPhew! we're passed the try-catch now!\n");
        System.out.println(hash.toString());
    }
}
