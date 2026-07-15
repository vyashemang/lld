package me.vyashemang;

import java.util.List;

public class FCFSRoomSelectionStrategy implements RoomSelectionStrategy {
    @Override
    public MeetingRoom selectRoom(List<MeetingRoom> meetingRoomList) {
        if(!meetingRoomList.isEmpty()) {
            return meetingRoomList.get(0);
        }
        return null;
    }
}
