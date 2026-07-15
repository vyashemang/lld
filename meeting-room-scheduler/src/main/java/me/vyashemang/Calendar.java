package me.vyashemang;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Calendar {
    private List<TimeSlot> bookingList = new ArrayList<>();

    public void add(TimeSlot slot) {
        bookingList.add(slot);
    }

    public void remove(TimeSlot slot){
        bookingList.remove(slot);
    }

    public boolean isOverLap(TimeSlot newSlot) {
        if (bookingList.isEmpty()) {
            return true;
        }
        for(TimeSlot slot : bookingList) {
            if (slot.isOverlap(newSlot)) {
                return true;
            }
        }
        return false;
    }
}
