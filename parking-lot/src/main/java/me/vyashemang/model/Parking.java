package me.vyashemang.model;

import lombok.Data;
import me.vyashemang.gate.EntryGate;
import me.vyashemang.gate.ExitGate;

import java.util.ArrayList;
import java.util.List;

@Data
public class Parking {
    private int id;
    private List<ParkingFloor> parkingFloors;
    private List<EntryGate> entryGates;
    private List<ExitGate> exitGates;

    public Parking(int id) {
        this.id = id;
        this.parkingFloors = new ArrayList<>();
        this.entryGates = new ArrayList<>();
        this.exitGates = new ArrayList<>();
    }

    public List<ParkingFloor> addParkingFloor(ParkingFloor parkingFloor) {
        this.parkingFloors.add(parkingFloor);
        return this.parkingFloors;
    }

    public List<ParkingFloor> removeParkingFloor(ParkingFloor parkingFloor) {
        this.parkingFloors.remove(parkingFloor);
        return this.parkingFloors;
    }

    public List<EntryGate> addEntryGate(EntryGate entryGate) {
        this.entryGates.add(entryGate);
        return this.entryGates;
    }

    public List<EntryGate> removeEntryGate(EntryGate exitGate) {
        this.entryGates.remove(exitGate);
        return this.entryGates;
    }

    public List<ExitGate> addExitGate(ExitGate exitGate) {
        this.exitGates.add(exitGate);
        return this.exitGates;
    }

    public List<ExitGate> removeExitGate(ExitGate exitGate) {
        this.exitGates.remove(exitGate);
        return this.exitGates;
    }
}
