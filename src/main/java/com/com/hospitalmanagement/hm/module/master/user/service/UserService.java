package com.com.hospitalmanagement.hm.module.master.user.service;


import com.com.hospitalmanagement.hm.module.master.user.dto.request.UserFilterDTO;
import com.com.hospitalmanagement.hm.module.master.user.dto.request.UserRequestDTO;
import com.com.hospitalmanagement.hm.module.master.user.dto.response.UserResponseDTO;

public interface UserService {

    UserResponseDTO create(UserRequestDTO request) ;

    UserResponseDTO getAll(UserFilterDTO filete) ;


}
