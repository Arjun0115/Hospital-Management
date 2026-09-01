package com.com.hospitalmanagement.hm.module.master.user.mapper.impl;

import com.com.hospitalmanagement.hm.module.master.user.dto.response.UserResponseDTO;
import com.com.hospitalmanagement.hm.module.master.user.entity.UserEntity;
import com.com.hospitalmanagement.hm.module.master.user.mapper.UserMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserMapperImpl implements UserMapper {
    @Override
    public UserResponseDTO toResponse(UserEntity entity) {

        if (entity == null) {
            return null;
        }

        UserResponseDTO response = new UserResponseDTO();

        response.setId(entity.getId());
        response.setUsername(entity.getUUsername());
        response.setFullName(entity.getUFullName());
        response.setEmail(entity.getUEmail());
        response.setPhone(entity.getUPhone());
        response.setRole(entity.getURole());
        response.setStatus(entity.getStatus());
        response.setCreatedAt(entity.getUCreatedAt());
        response.setUpdatedAt(entity.getUUpdatedAt());

        return response;
    }

    @Override
    public List<UserResponseDTO> toListResponse(List<UserEntity> entities) {

        if (entities == null) {
            return null;
        }

        List<UserResponseDTO> list = new ArrayList<>(entities.size()) ;

        for(UserEntity entity : entities){
            list.add(toResponse(entity)) ;
        }

        return list ;
    }
}
