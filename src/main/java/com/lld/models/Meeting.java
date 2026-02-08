package com.lld.models;

import java.util.Date;
import java.util.List;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class Meeting {
    private String id;
    private String startTime;
    private String endTime;
    private Date date;
    private Room room;
    private List<User> attendes;
    private User organizer;
    private Status status;

    public void addUser(User user){
        this.attendes.add(user);
    }
}
