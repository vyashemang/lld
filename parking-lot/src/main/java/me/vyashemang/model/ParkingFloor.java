package me.vyashemang.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import me.vyashemang.enums.SpotType;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
public class ParkingFloor {
    private int id;
    private Map<SpotType, List<ParkingSpot>> parkingSpots;
//    private List<DisplayBoard> displayBoards; todo: implement in later version
}
