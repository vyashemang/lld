package me.vyashemang.gate;

import me.vyashemang.model.PaymentInfo;
import me.vyashemang.model.Ticket;
import me.vyashemang.service.ParkingService;

public class ExitGate {
    private int id;
    private ParkingService parkingService;

    public ExitGate(int id, ParkingService parkingService) {
        this.id = id;
        this.parkingService = parkingService;
    }

    public PaymentInfo checkout(Ticket ticket) {
        return parkingService.unparkVehicle(ticket);
    }
}
