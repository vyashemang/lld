package me.vyashemang.gate;

import me.vyashemang.model.Ticket;
import me.vyashemang.model.Vehicle;
import me.vyashemang.service.ParkingService;

public class EntryGate {
    private int id;
    private ParkingService parkingService;

    public EntryGate(int id, ParkingService parkingService) {
        this.id = id;
        this.parkingService = parkingService;
    }

    public Ticket createTicket(Vehicle vehicle) {
        return parkingService.parkVehicle(vehicle);
    }
}
