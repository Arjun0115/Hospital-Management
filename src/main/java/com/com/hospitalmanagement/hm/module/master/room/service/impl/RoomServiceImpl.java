package com.com.hospitalmanagement.hm.module.master.room.service.impl;

import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.exception.ResourceNotFoundException;
import com.com.hospitalmanagement.hm.module.master.room.dto.request.RoomFilterDTO;
import com.com.hospitalmanagement.hm.module.master.room.dto.request.RoomRequestDTO;
import com.com.hospitalmanagement.hm.module.master.room.dto.response.RoomResponseDTO;
import com.com.hospitalmanagement.hm.module.master.room.entity.RoomEntity;
import com.com.hospitalmanagement.hm.module.master.room.mapper.RoomMapper;
import com.com.hospitalmanagement.hm.module.master.room.repostitory.RoomRepository;
import com.com.hospitalmanagement.hm.module.master.room.service.RoomService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
@AllArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository repository ;
    private final RoomMapper mapper ;

    @Override
    public RoomResponseDTO create(RoomRequestDTO request) {

        RoomEntity entity = new RoomEntity() ;

        entity.setRNo(request.getRNo());
        entity.setRType(request.getRType());

        if(request.getStatus() == null){
            entity.setStatus(StatusEnms.A);
        }
        else{
            entity.setStatus(request.getStatus());
        }

        entity = repository.save(entity) ;

        return mapper.toResponse(entity);
    }

    @Override
    public RoomResponseDTO update(Long id, RoomRequestDTO request) {

        RoomEntity entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Room not found")) ;

        if(entity.getStatus() != StatusEnms.X){

            if(Objects.nonNull(request.getRNo())){
                entity.setRNo(request.getRNo());
            }

            if(request.getRType() != null){
                entity.setRType(request.getRType());
            }

            if(request.getStatus() != StatusEnms.X){
                entity.setStatus(request.getStatus());
            }

            entity = repository.save(entity) ;

        }
        else {
            throw new ResourceNotFoundException("Doctor not found") ;
        }

        return mapper.toResponse(entity);
    }

    @Override
    public List<RoomResponseDTO> getAll(RoomFilterDTO filter) {
        return List.of();
    }

    @Override
    public List<RoomResponseDTO> getById(Long id) {
        return List.of();
    }

    @Override
    public RoomResponseDTO softDelete(Long id) {
        return null;
    }

    @Override
    public RoomResponseDTO hardDelete(Long id) {
        return null;
    }
}
