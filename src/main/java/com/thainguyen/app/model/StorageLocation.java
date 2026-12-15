package com.thainguyen.app.model;

public abstract class StorageLocation {
    private final String code;
    private int used;

    /**
     * 
     * @param code the storage location code to identify it by 
     */
    protected StorageLocation(String code) { this.code = code; }
    
    public String code() { return this.code; }

    public abstract int capacity(); // each subclass decides

    public boolean canHold(int qty) {
        return (this.used + qty <= this.capacity());
    }
    
    public void store(int qty) {
        if (this.canHold(qty)) { this.used += qty; }
        else { throw new IllegalStateException("Quantity exceeds storage capacity."); }
    }

    public String toString() {
        return "%s %s %d/%d".formatted(getClass().getSimpleName(), this.code(), this.used, this.capacity());
    }

}
