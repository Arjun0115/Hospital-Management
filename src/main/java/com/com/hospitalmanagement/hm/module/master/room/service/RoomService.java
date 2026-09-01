package com.com.hospitalmanagement.hm.module.master.room.service;


import com.com.hospitalmanagement.hm.module.master.room.dto.request.RoomFilterDTO;
import com.com.hospitalmanagement.hm.module.master.room.dto.request.RoomRequestDTO;
import com.com.hospitalmanagement.hm.module.master.room.dto.response.RoomResponseDTO;

import java.util.List;

public interface RoomService {

    RoomResponseDTO create(RoomRequestDTO request) ;

    RoomResponseDTO update(Long id , RoomRequestDTO request) ;

    List<RoomResponseDTO> getAll(RoomFilterDTO filter) ;

    List<RoomResponseDTO> getById(Long id) ;

    RoomResponseDTO softDelete(Long id) ;

    RoomResponseDTO hardDelete(Long id) ;

}
