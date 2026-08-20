package com.com.hospitalmanagement.hm.module.master.room.dto.response;

import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.roomenms.RoomTypesEnums;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomResponseDTO {

    private Long Id ;

    private long rNo ;

    private RoomTypesEnums rType ;

    private StatusEnms status ;
}
