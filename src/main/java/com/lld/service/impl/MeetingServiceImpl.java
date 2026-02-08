package com.lld.service.impl;

import java.sql.Date;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

import com.lld.Dao.Dao;
import com.lld.models.Meeting;
import com.lld.models.MeetingCalendar;
import com.lld.models.NotiFactory;
import com.lld.models.NotificationTypes;
import com.lld.models.Room;
import com.lld.models.RoomStatus;
import com.lld.models.Status;
import com.lld.models.User;
import com.lld.service.MeetingService;
import com.lld.service.NotificationService;

public class MeetingServiceImpl implements MeetingService {

    private final Dao dao;
    private final NotiFactory notiFactory;

    public MeetingServiceImpl() {
        this.dao = new Dao();
        this.notiFactory = new NotiFactory();
    }

    @Override
    public List<RoomStatus> getFreeRooms(Date date, String startTime, String endTime) {
        List<Room> rooms = dao.getRooms();
        MeetingCalendar meetingCalendar = dao.getMeetingCalendar(date);
        HashSet<Room> bookedRooms = new HashSet<>();
        for (Meeting m : meetingCalendar.getMeetings()) {
            if (m.getEndTime().compareTo(startTime) <= 0 || m.getStartTime().compareTo(endTime) >= 0) {
                bookedRooms.add(m.getRoom());
            }
        }
        List<RoomStatus> roomsList = new ArrayList<>();
        for (Room r : rooms) {
            if (!bookedRooms.contains(r)) {
                roomsList.add(RoomStatus.builder().room(r).status(Status.EMPTY).build());
            } else {
                roomsList.add(RoomStatus.builder().room(r).status(Status.BOOKED).build());
            }
        }
        return roomsList;
    }

    @Override
    public Meeting bookMeeting(String roomId, String startTime, String endTime, Date date, List<User> attendes,
            User user) {
        Room room = dao.getRoom(roomId);
        List<User> finalAttendes = new ArrayList<>(attendes);
        finalAttendes.add(user);

        Meeting meeting = Meeting.builder()
                .id(UUID.randomUUID().toString())
                .attendes(finalAttendes)
                .startTime(startTime)
                .endTime(endTime)
                .room(room)
                .status(Status.CANCELLED) // Default status
                .build();

        MeetingCalendar meetingCalendar = dao.getMeetingCalendar(date);

        synchronized (room) {
            boolean hasOverlap = false;
            for (Meeting m : meetingCalendar.getMeetings()) {
                if (m.getRoom().getId().equals(room.getId()) && m.getStatus() == Status.BOOKED) {
                    if (startTime.compareTo(m.getEndTime()) < 0 && endTime.compareTo(m.getStartTime()) > 0) {
                        hasOverlap = true;
                        break;
                    }
                }
            }

            if (!hasOverlap) {
                meeting.setStatus(Status.BOOKED);
                meetingCalendar.addMeeting(meeting);
                dao.saveMeetingCalendar(meetingCalendar);
            }
        }

        NotificationTypes type = (meeting.getStatus() == Status.BOOKED) ? NotificationTypes.BOOKED
                : NotificationTypes.CANCELLED;

        NotificationService notificationService = notiFactory.getService(type);
        dao.saveMeeting(meeting);
        notificationService.notify(finalAttendes);

        return meeting;
    }
}
