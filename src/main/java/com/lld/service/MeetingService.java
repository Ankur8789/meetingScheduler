package com.lld.service;

import java.sql.Date;
import java.util.List;

import com.lld.models.Meeting;
import com.lld.models.RoomStatus;
import com.lld.models.User;

public interface MeetingService {
    public List<RoomStatus> getFreeRooms(Date date, String StartTime, String endTime);
    public Meeting bookMeeting(String roomId , String startTime , String endTime , Date date,List<User> attendes , User userMap);
}
