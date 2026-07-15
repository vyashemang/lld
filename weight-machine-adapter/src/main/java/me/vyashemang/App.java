package me.vyashemang;

import me.vyashemang.Adaptee.WeightMachineForBabies;
import me.vyashemang.Adapter.WeightMachineAdapter;
import me.vyashemang.Adapter.WeightMachineAdapterImpl;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        WeightMachineAdapter weightMachineAdapter = new WeightMachineAdapterImpl(new WeightMachineForBabies());

        System.out.println(weightMachineAdapter.getWeightInKg());
    }
}
