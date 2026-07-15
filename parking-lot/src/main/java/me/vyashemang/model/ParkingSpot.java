package me.vyashemang.model;

import lombok.Data;
import me.vyashemang.enums.SpotType;


@Data
public class ParkingSpot {
    private String id;
    private SpotType spotType;
    private boolean isAvailable;

    public ParkingSpot(String id, SpotType spotType) {
        this.id = id;
        this.spotType = spotType;
        this.isAvailable = true;
    }

    public boolean reserveSpot() {
        if (!this.isAvailable) {
            System.out.println("SPOT NOT AVAILABLE");
            return false;
        }
        this.isAvailable = false;
        System.out.println("SPOT RESERVED");
        return true;
    }

    public boolean vacantSpot() {
        this.isAvailable = true;
        System.out.println("SPOT VACANT");
        return true;
    }
}
