package com.com.hospitalmanagement.hm.module.master.doctor.mapper;


import com.com.hospitalmanagement.hm.module.master.doctor.dto.response.DoctorResponseDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.entity.DoctorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

public interface DoctorMapper {


    DoctorResponseDTO toResponse(DoctorEntity entity) ;


    List<DoctorResponseDTO> toListResponse(List<DoctorEntity> entities) ;

}
