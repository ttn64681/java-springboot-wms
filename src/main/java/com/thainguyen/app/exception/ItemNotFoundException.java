package com.thainguyen.app.exception;

public class ItemNotFoundException extends RuntimeException{
    private final String sku;

    public ItemNotFoundException(String sku) {
        super("SKU not found in inventory: " + sku);
        this.sku = sku;
    }

    public String getSku() {
        return this.sku;
    }
}