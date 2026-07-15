package me.vyashemang;

import me.vyashemang.enums.SpotType;
import me.vyashemang.enums.VehicleType;
import me.vyashemang.gate.EntryGate;
import me.vyashemang.gate.ExitGate;
import me.vyashemang.model.*;
import me.vyashemang.payment.PaymentStrategy;
import me.vyashemang.payment.UPIPaymentStrategy;
import me.vyashemang.service.ParkingService;
import me.vyashemang.spotfinding.FirstAvailableStrategy;
import me.vyashemang.spotfinding.SpotFindingStrategy;

import java.util.*;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws InterruptedException {
        // create parking floors
        List<ParkingFloor> parkingFloors = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            // create parking spots
            Map<SpotType, List<ParkingSpot>> parkingSpots = new HashMap<>();
            parkingSpots.put(SpotType.BIKE, createParkingSpot(SpotType.BIKE, 20));
            parkingSpots.put(SpotType.COMPACT, createParkingSpot(SpotType.COMPACT, 10));
            parkingSpots.put(SpotType.LARGE, createParkingSpot(SpotType.LARGE, 5));

            parkingFloors.add(new ParkingFloor(i, parkingSpots));
        }

        Parking parking = new Parking(1);
        parking.setParkingFloors(parkingFloors);

        // create parking service
        SpotFindingStrategy spotFindingStrategy = new FirstAvailableStrategy();
        PaymentStrategy paymentStrategy = new UPIPaymentStrategy();

        ParkingService parkingService = new ParkingService(spotFindingStrategy, parking, paymentStrategy);

        // create entry gates
        List<EntryGate> entryGates = createEntryGates(2, parkingService);

        // create exit gates
        List<ExitGate> exitGates = createExitGates(2, parkingService);

        parking.setEntryGates(entryGates);
        parking.setExitGates(exitGates);

        Vehicle vehicle =
                new Vehicle("GJ01AB1234", VehicleType.CAR);

        Ticket ticket = entryGates.get(0).createTicket(vehicle);
        System.out.println(ticket);

        Thread.sleep(2000);

        PaymentInfo paymentInfo =
                exitGates.get(1).checkout(ticket);

        System.out.println(paymentInfo);

    }

    private static List<ParkingSpot> createParkingSpot(SpotType spotType, int numberOfSpots) {
        List<ParkingSpot> parkingSpots = new ArrayList<>();
        for (int i = 0; i < numberOfSpots; i++) {
            parkingSpots.add(new ParkingSpot(UUID.randomUUID().toString(), spotType));
        }
        return parkingSpots;
    }

    private static List<EntryGate> createEntryGates(int numberOfGates, ParkingService parkingService) {
        List<EntryGate> entryGates = new ArrayList<>();
        for (int i = 0; i < numberOfGates; i++) {
            entryGates.add(new EntryGate(i, parkingService));
        }
        return entryGates;
    }

    private static List<ExitGate> createExitGates(int numberOfGates, ParkingService parkingService) {
        List<ExitGate> exitGates = new ArrayList<>();
        for (int i = 0; i < numberOfGates; i++) {
            exitGates.add(new ExitGate(i, parkingService));
        }
        return exitGates;
    }
}
