package com.com.hospitalmanagement.hm.module.master.room.dto.request;


import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.roomenms.RoomTypesEnums;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class RoomRequestDTO {


    private long rNo ;

    private RoomTypesEnums rType ;

    private StatusEnms status ;

}
