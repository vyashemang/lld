package me.vyashemang;

import java.util.ArrayList;
import java.util.List;

public class MeetingRoomController {
    List<MeetingRoom> meetingRooms = new ArrayList<>();

    public void addMeetingRoom(MeetingRoom room) {
        this.meetingRooms.add(room);

    }

    public List<MeetingRoom> getAvailableRooms(TimeSlot timeSlot, int numOfUsers) {
        List<MeetingRoom> availableMeetingRooms = new ArrayList<>();
        for(MeetingRoom meetingRoom : meetingRooms) {
            if (meetingRoom.getCapacity() >= numOfUsers && meetingRoom.isAvailable(timeSlot)) {
                availableMeetingRooms.add(meetingRoom);
            }
        }

        return availableMeetingRooms;
    }


}
