package com.com.hospitalmanagement.hm.module.master.patient.service;

import com.com.hospitalmanagement.hm.module.master.patient.dto.request.PatientFilterDTO;
import com.com.hospitalmanagement.hm.module.master.patient.dto.request.PatientRequestDTO;
import com.com.hospitalmanagement.hm.module.master.patient.dto.response.PatientResponseDTO;

import java.util.List;

public interface PatientService {


    PatientResponseDTO create(PatientRequestDTO request) ;

    PatientResponseDTO update(Long id , PatientRequestDTO request) ;

    List<PatientResponseDTO> getAll(PatientFilterDTO filter) ;

    List<PatientResponseDTO> getById(Long id) ;

    PatientResponseDTO softDelete(Long id) ;

    PatientResponseDTO hardDelete(Long id) ;


}
