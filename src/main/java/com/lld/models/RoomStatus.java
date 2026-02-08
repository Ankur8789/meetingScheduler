package com.lld.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class RoomStatus {
    private Room room;
    private Status status;
}
