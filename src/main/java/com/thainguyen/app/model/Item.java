package com.thainguyen.app.model;

import java.math.BigDecimal;
import java.util.*;

public class Item {
    private final String sku;
    private String name;
    private BigDecimal unitPrice;

    /**
     * Creates new Item w/ initial values.
     * 
     * @param sku the initial sku
     * @param name the initial name
     * @param the initial unit price
     * @throws IllegalArgumentException if sku is blank or unitPrice is negative
     */
    public Item(String sku, String name, BigDecimal unitPrice) {
        if (sku == null || sku.isBlank() || unitPrice == null ||  unitPrice.signum() < 0) { // signum represents sign of num
            throw new IllegalArgumentException(String.format("SKU must be provided and cannot be empty. "
            + "Unit price cannot be null nor negative.")
        ); 
        }
        this.sku = sku;
        this.name = name;
        this.unitPrice = unitPrice;
    }

    public String getSku() { return this.sku; }
    public String getName() { return this.name; }
    public BigDecimal getUnitPrice() { return this.unitPrice; }

    public void reprice(BigDecimal newPrice) {
        if (newPrice == null || newPrice.signum() < 0) { 
            throw new IllegalArgumentException("Unit price cannot be null nor negative.");
        }
        this.unitPrice = newPrice;
    }

    /**
     * Method override: Compares whether the current item is equal to a given object.
     * The object is equal if it also is an Item and shares the same sku as the current item.
     * 
     * @param obj the second object to compare with
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) { return true; }
        if (obj == null || getClass() != obj.getClass()) { return false; }
        Item item2 = (Item)obj;
        return this.sku.equals(item2.sku);
    }
    /**
     * Method override: Generates hash code based on sku.
     */
    @Override
    public int hashCode() { return Objects.hash(this.sku); }

    public String toString() { return "<Item> sku: %s, name: %s, unitPrice: %.2f".formatted(sku,name,unitPrice); }
}
