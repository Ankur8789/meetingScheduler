package com.lld.models;

import java.util.Date;
import java.util.List;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Builder
@Getter
@Setter
public class MeetingCalendar {
    private Date date;
    private List<Meeting> meetings;

    public void addMeeting(Meeting meeting){
        this.meetings.add(meeting);
    }
}
