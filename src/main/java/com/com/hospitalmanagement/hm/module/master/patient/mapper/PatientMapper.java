package com.com.hospitalmanagement.hm.module.master.patient.mapper;

import com.com.hospitalmanagement.hm.module.master.patient.dto.response.PatientResponseDTO;
import com.com.hospitalmanagement.hm.module.master.patient.entity.PatientEntity;

import java.util.List;

public interface PatientMapper {

    PatientResponseDTO toResponse(PatientEntity entity) ;

    List<PatientResponseDTO> toResponseList(List<PatientEntity> entities) ;

}
