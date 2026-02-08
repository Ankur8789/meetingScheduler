package com.lld.Dao;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import com.lld.models.Meeting;
import com.lld.models.MeetingCalendar;
import com.lld.models.Room;
import com.lld.models.User;
// import com.lld.service.Rooms;

public class Dao {
    
    private final ConcurrentHashMap<String,Meeting> meetingMap;
    private final ConcurrentHashMap<Date,MeetingCalendar> meetingCalendarMap;
    private final ConcurrentHashMap<String,Room> roomMap;
    private final ConcurrentHashMap<String,User> userMap;

    public Dao(){
        this.meetingCalendarMap = new ConcurrentHashMap<>();
        this.meetingMap = new ConcurrentHashMap<>();
        this.roomMap = new ConcurrentHashMap<>();
        this.userMap = new ConcurrentHashMap<>();
    }
    public List<Room> getRooms() {
       return this.roomMap.values().stream().toList();
    }
    public MeetingCalendar getMeetingCalendar(Date date) {
        if(this.meetingCalendarMap.contains(date))return this.meetingCalendarMap.get(date);
        this.meetingCalendarMap.put(date, MeetingCalendar.builder().date(date).meetings(new ArrayList<>()).build());
        return this.meetingCalendarMap.get(date);                          
    }

    public Room getRoom(String id){
        return this.roomMap.get(id);
    }
    public void saveMeetingCalendar(MeetingCalendar meetingCalendar) {
       this.meetingCalendarMap.put(meetingCalendar.getDate(), meetingCalendar);
    }
    public void saveMeeting(Meeting meeting) {
        this.meetingMap.put(meeting.getId(),meeting);
    }
}
