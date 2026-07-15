package me.vyashemang;

import lombok.Data;

@Data
public class MeetingRoom {
    String id;
     String name;
     int capacity;
     Calendar calendar;
     Location location;
     Meeting meeting;

    public MeetingRoom(String id, Location location, int capacity) {
        this.id = id;
        this.location = location;
        this.capacity = capacity;
        this.calendar = new Calendar();
    }

    public boolean isAvailable(TimeSlot slot) {
        return this.calendar.isOverLap(slot);
    }
}


