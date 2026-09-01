package com.com.hospitalmanagement.hm.module.master.user.mapper;


import com.com.hospitalmanagement.hm.module.master.user.dto.response.UserResponseDTO;
import com.com.hospitalmanagement.hm.module.master.user.entity.UserEntity;

import java.util.List;

public interface UserMapper {

    UserResponseDTO toResponse(UserEntity entity) ;

    List<UserResponseDTO> toListResponse( List<UserEntity> entities) ;

}
