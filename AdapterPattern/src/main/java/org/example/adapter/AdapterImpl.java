package org.example.adapter;

import org.example.adaptee.Weight;

public class AdapterImpl implements Adapter {

    Weight weight;
    public AdapterImpl(Weight weight) {
        this.weight = weight;
    }

    @Override
    public double getWeightInKG() {
        double weightInPounds = weight.getWeightInPounds();
        // conversion
        System.out.println("get weight in kg: " );
        return weightInPounds*.45;
    }
}
