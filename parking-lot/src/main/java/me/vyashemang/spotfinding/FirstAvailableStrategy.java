package me.vyashemang.spotfinding;

import me.vyashemang.enums.SpotType;
import me.vyashemang.enums.VehicleType;
import me.vyashemang.model.Parking;
import me.vyashemang.model.ParkingSpot;
import me.vyashemang.model.Vehicle;

import java.util.List;
import java.util.Objects;

public class FirstAvailableStrategy implements SpotFindingStrategy {
    @Override
    public ParkingSpot findSpot(Parking parking, Vehicle vehicle) {

        SpotType spotType;

        if (vehicle.getVehicleType() == VehicleType.CAR) {
            spotType = SpotType.COMPACT;
        } else if (vehicle.getVehicleType() == VehicleType.BIKE) {
            spotType = SpotType.BIKE;
        } else {
            spotType = SpotType.LARGE;
        }

        return parking.getParkingFloors().stream()
                .map(parkingFloor -> parkingFloor.getParkingSpots().get(spotType))
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .filter(ParkingSpot::isAvailable)
                .findFirst().get();
    }
}
