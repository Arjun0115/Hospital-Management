package com.com.hospitalmanagement.hm.module.master.room.mapper.impl;

import com.com.hospitalmanagement.hm.module.master.room.dto.response.RoomResponseDTO;
import com.com.hospitalmanagement.hm.module.master.room.entity.RoomEntity;
import com.com.hospitalmanagement.hm.module.master.room.mapper.RoomMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RoomMapperImpl implements RoomMapper {



    @Override
    public RoomResponseDTO toResponse(RoomEntity entity) {
        if( entity == null){
            return null ;
        }

        RoomResponseDTO response = new RoomResponseDTO() ;

        response.setId(entity.getRId());
        response.setRNo(entity.getRNo());
        response.setRType(entity.getRType());
        response.setStatus(entity.getStatus());

        return response ;
    }

    @Override
    public List<RoomResponseDTO> toListResponse(List<RoomEntity> entities) {

        if(entities == null){
            return null ;
        }

        List<RoomResponseDTO> list = new ArrayList<>(entities.size()) ;

        for(RoomEntity entity : entities){
            list.add(toResponse(entity)) ;
        }


        return list ;
    }
}
