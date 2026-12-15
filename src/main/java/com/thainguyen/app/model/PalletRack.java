package com.thainguyen.app.model;

import com.thainguyen.app.model.StorageLocation;

public class PalletRack extends StorageLocation{
    public PalletRack(String code) { super(code); }

    @Override public int capacity() { return 1000; }
}
