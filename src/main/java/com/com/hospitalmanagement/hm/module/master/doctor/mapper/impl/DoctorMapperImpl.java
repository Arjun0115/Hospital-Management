package com.com.hospitalmanagement.hm.module.master.doctor.mapper.impl;

import com.com.hospitalmanagement.hm.module.master.doctor.dto.response.DoctorResponseDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.entity.DoctorEntity;
import com.com.hospitalmanagement.hm.module.master.doctor.mapper.DoctorMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class DoctorMapperImpl implements DoctorMapper {

    @Override
    public DoctorResponseDTO toResponse(DoctorEntity entity) {
        if ( entity == null ) {
            return null;
        }

        DoctorResponseDTO doctorResponseDTO = new DoctorResponseDTO();
        doctorResponseDTO.setId(entity.getDId());
        doctorResponseDTO.setName( entity.getDName() );
        doctorResponseDTO.setSpecialization( entity.getDSpecialization() );
        doctorResponseDTO.setType( entity.getDType() );
        doctorResponseDTO.setDepartment( entity.getDDepartment() );
        doctorResponseDTO.setStatus( entity.getStatus() );

        return doctorResponseDTO;
    }

    @Override
    public List<DoctorResponseDTO> toListResponse(List<DoctorEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<DoctorResponseDTO> list = new ArrayList<>( entities.size() );
        for ( DoctorEntity doctorEntity : entities ) {
            list.add( toResponse( doctorEntity ) );
        }

        return list;
    }


}
