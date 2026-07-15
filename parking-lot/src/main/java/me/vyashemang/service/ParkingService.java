package me.vyashemang.service;

import me.vyashemang.enums.PaymentStatus;
import me.vyashemang.model.*;
import me.vyashemang.payment.PaymentStrategy;
import me.vyashemang.spotfinding.SpotFindingStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingService {

    private SpotFindingStrategy spotFindingStrategy;
    private Parking parking;
    private PaymentStrategy paymentStrategy;

    public ParkingService(SpotFindingStrategy spotFindingStrategy, Parking parking, PaymentStrategy paymentStrategy) {
        this.spotFindingStrategy = spotFindingStrategy;
        this.parking = parking;
        this.paymentStrategy = paymentStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSpot parkingSpot = spotFindingStrategy.findSpot(parking, vehicle);
        parkingSpot.reserveSpot();

        return new Ticket().setVehicle(vehicle).setParkingSpot(parkingSpot).setStartTime(LocalDateTime.now());
    }

    public PaymentInfo unparkVehicle(Ticket ticket) {
        ticket.getParkingSpot().vacantSpot();

        long amount = calculatePayment(ticket);

        return paymentStrategy.pay(amount);
    }

    private long calculatePayment(Ticket ticket) {
        return Duration.between(ticket.getStartTime(), LocalDateTime.now()).toMillis() * 100;
    }


}
