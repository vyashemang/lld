package me.vyashemang;

import java.util.List;

public class MeetingScheduler {
    RoomSelectionStrategy roomSelectionStrategy;
    MeetingRoomController meetingRoomController;

    public MeetingScheduler(RoomSelectionStrategy roomSelectionStrategy, MeetingRoomController meetingRoomController) {
        this.roomSelectionStrategy = roomSelectionStrategy;
        this.meetingRoomController = meetingRoomController;
    }

    public MeetingRoom scheduleMeeting(int meetingId, String title, List<User> users, TimeSlot timeSlot) {
        // find available meeting room
        List<MeetingRoom> availableMeetingRoomList = meetingRoomController.getAvailableRooms(timeSlot, users.size());

        if (!availableMeetingRoomList.isEmpty()) {
            MeetingRoom selectedMeetingRoom = roomSelectionStrategy.selectRoom(availableMeetingRoomList);

            // create meeting with required details
            selectedMeetingRoom.meeting = new Meeting(meetingId, title, users, selectedMeetingRoom, timeSlot);
            selectedMeetingRoom.calendar.add(timeSlot);

            // send notification
            selectedMeetingRoom.meeting.notifyUsers();

            return selectedMeetingRoom;
        } else {
            System.out.println("No meeting rooms available");
            return null;
        }
    }
}
