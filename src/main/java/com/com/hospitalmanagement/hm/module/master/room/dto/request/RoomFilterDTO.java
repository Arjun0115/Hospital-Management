package com.com.hospitalmanagement.hm.module.master.room.dto.request;


import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.roomenms.RoomTypesEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoomFilterDTO {

    private Long id ;

    private RoomTypesEnums rType ;

    private StatusEnms status ;

    private String globalSearch ;


}
