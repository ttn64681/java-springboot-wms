package com.thainguyen.app.model;

import com.thainguyen.app.model.StorageLocation;

public class Bin extends StorageLocation {
    public Bin(String code) { super(code); }

    @Override public int capacity() { return 50; }
}
