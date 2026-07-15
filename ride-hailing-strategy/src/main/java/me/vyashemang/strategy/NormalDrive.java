package me.vyashemang.strategy;

public class NormalDrive implements Drive {
    @Override
    public void drive() {
        System.out.println("This is normal driving");
    }
}
