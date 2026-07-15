package me.vyashemang.context;

import me.vyashemang.strategy.Drive;

public class LuxuryVehicle extends Vehicle {

    public LuxuryVehicle(Drive driveCapability) {
        super(driveCapability);
    }

    @Override
    public void drive() {
        super.drive();
    }
}
