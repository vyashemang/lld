package me.vyashemang;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Meeting {
    private int id;
    private String title;
    private List<User> userList;
    private MeetingRoom meetingRoom;
    private TimeSlot timeSlot;

    public void notifyUsers() {
        userList.forEach(user -> {
            user.update("meeting scheduled");
        });
    }
}
