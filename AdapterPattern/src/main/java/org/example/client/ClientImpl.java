package org.example.client;

import org.example.adapter.Adapter;

public class ClientImpl implements Client{

    Adapter adapter;
    public ClientImpl(Adapter adapter) {
        this.adapter = adapter;
    }

    @Override
    public void weightInKilograms() {
        System.out.println(adapter.getWeightInKG());
    }
}
