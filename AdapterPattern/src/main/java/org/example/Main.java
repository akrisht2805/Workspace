package org.example;

import org.example.adaptee.Weight;
import org.example.adaptee.WeightImpl;
import org.example.adapter.Adapter;
import org.example.adapter.AdapterImpl;
import org.example.client.Client;
import org.example.client.ClientImpl;

// It will act as bridge between Existing Interface and Expected Interface
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Weight weight = new WeightImpl();
        Adapter adapter = new AdapterImpl(weight);
        Client client = new ClientImpl(adapter);
        client.weightInKilograms();


        //Main as a client
        System.out.println(new AdapterImpl(new WeightImpl()).getWeightInKG());
    }
}
