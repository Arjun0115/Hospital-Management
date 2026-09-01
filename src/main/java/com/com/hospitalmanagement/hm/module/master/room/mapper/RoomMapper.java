package com.com.hospitalmanagement.hm.module.master.room.mapper;

import com.com.hospitalmanagement.hm.module.master.room.dto.response.RoomResponseDTO;
import com.com.hospitalmanagement.hm.module.master.room.entity.RoomEntity;

import java.util.List;

public interface RoomMapper {


    RoomResponseDTO toResponse(RoomEntity entity) ;

    List<RoomResponseDTO> toListResponse( List<RoomEntity> entities) ;

}
