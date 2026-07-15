package me.vyashemang.spotfinding;

import me.vyashemang.model.Parking;
import me.vyashemang.model.ParkingFloor;
import me.vyashemang.model.ParkingSpot;
import me.vyashemang.model.Vehicle;

public interface SpotFindingStrategy {
    ParkingSpot findSpot(Parking floor, Vehicle vehicle);
}
