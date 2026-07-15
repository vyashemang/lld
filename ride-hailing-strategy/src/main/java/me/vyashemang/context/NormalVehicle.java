package me.vyashemang.context;

import me.vyashemang.strategy.Drive;

public class NormalVehicle extends Vehicle {
    public NormalVehicle(Drive driveCapability) {
        super(driveCapability);
    }

    @Override
    public void drive() {
        super.drive();
    }
}
