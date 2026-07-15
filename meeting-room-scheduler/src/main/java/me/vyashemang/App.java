package me.vyashemang;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        MeetingRoom room1 = new MeetingRoom("Room1", new Location(1, "101"), 3);
        MeetingRoom room2 = new MeetingRoom("Room2", new Location(1, "101"), 2);
        MeetingRoom room3 = new MeetingRoom("Room3", new Location(1, "101"), 5);

        MeetingRoomController controller = new MeetingRoomController();

        // Add meeting rooms
        controller.addMeetingRoom(room1);
        controller.addMeetingRoom(room2);
        controller.addMeetingRoom(room3);

        // Create participants
        User p1 = new User("ABC", "abc@gmail.com");
        User p2 = new User("XYZ", "xyz@gmail.com");

        List<User> participants = new ArrayList<>();
        participants.add(p1);
        participants.add(p2);

        // Create a meeting
        MeetingScheduler scheduler = new MeetingScheduler(new FCFSRoomSelectionStrategy(), controller);
        scheduler.scheduleMeeting(1, "Archiving Discussion", participants, new TimeSlot(2, 3));
        scheduler.scheduleMeeting(2, "Workflow Discussion", participants, new TimeSlot(2, 3));

    }
}
