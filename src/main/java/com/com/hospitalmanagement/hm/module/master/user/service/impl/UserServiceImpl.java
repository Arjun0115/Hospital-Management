package com.com.hospitalmanagement.hm.module.master.user.service.impl;

import com.com.hospitalmanagement.hm.module.master.user.dto.request.UserFilterDTO;
import com.com.hospitalmanagement.hm.module.master.user.dto.request.UserRequestDTO;
import com.com.hospitalmanagement.hm.module.master.user.dto.response.UserResponseDTO;
import com.com.hospitalmanagement.hm.module.master.user.service.UserService;
import org.springframework.stereotype.Component;


@Component
public class UserServiceImpl implements UserService {
    @Override
    public UserResponseDTO create(UserRequestDTO request) {
        return null;
    }

    @Override
    public UserResponseDTO getAll(UserFilterDTO filete) {
        return null;
    }
}
