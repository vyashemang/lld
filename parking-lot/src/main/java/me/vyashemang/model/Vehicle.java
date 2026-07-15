package me.vyashemang.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import me.vyashemang.enums.VehicleType;

@Data
@AllArgsConstructor
public class Vehicle {
    private String number;
    private VehicleType vehicleType;
}
