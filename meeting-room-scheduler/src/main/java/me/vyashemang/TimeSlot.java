package me.vyashemang;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TimeSlot {
    private int startTime;
    private int endTime;



    public boolean isOverlap(TimeSlot slot) {
        return Math.max(this.startTime, slot.startTime) <
                Math.min(this.endTime, slot.endTime);
    }
}
