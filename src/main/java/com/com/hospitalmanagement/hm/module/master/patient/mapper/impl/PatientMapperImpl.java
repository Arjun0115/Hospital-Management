package com.com.hospitalmanagement.hm.module.master.patient.mapper.impl;


import com.com.hospitalmanagement.hm.module.master.patient.dto.response.PatientResponseDTO;
import com.com.hospitalmanagement.hm.module.master.patient.entity.PatientEntity;
import com.com.hospitalmanagement.hm.module.master.patient.mapper.PatientMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class PatientMapperImpl implements PatientMapper {


    @Override
    public PatientResponseDTO toResponse(PatientEntity entity){

        if(entity == null){
            return null ;
        }

        PatientResponseDTO response = new PatientResponseDTO() ;

        response.setId(entity.getPId());
        response.setName(entity.getPName());
        response.setAge(entity.getPAge());
        response.setGender(entity.getPGender());
        response.setPhone(entity.getPPhone());
        response.setAddress(entity.getPAddress());
        response.setVisitDate(entity.getPVisitDate());
        response.setAdmitDate(entity.getPAdmitDate());
        response.setDischargeDate(entity.getPDischargeDate());
        response.setStatus(entity.getStatus());

        return response ;

    }

    @Override
    public List<PatientResponseDTO> toResponseList(List<PatientEntity> entities){
        if(entities == null){
            return null ;
        }

        List<PatientResponseDTO> response = new ArrayList<>( entities.size() );
        for ( PatientEntity entity : entities ) {
            response.add( toResponse( entity ) );
        }

        return response ;
    }

}
