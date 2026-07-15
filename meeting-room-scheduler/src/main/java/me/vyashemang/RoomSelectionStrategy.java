package me.vyashemang;

import java.util.List;

public interface RoomSelectionStrategy {
    public MeetingRoom selectRoom(List<MeetingRoom> meetingRoomList);
}
