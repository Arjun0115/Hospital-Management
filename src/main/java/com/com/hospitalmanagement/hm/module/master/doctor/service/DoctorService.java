package com.com.hospitalmanagement.hm.module.master.doctor.service;

import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorFilterDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorRequestDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.response.DoctorResponseDTO;

import java.util.List;

public interface DoctorService {

    DoctorResponseDTO create(DoctorRequestDTO request) ;

    DoctorResponseDTO update(Long id , DoctorRequestDTO request) ;

    List<DoctorResponseDTO> getAll(DoctorFilterDTO filter) ;

    List<DoctorResponseDTO> findById(Long id) ;

    DoctorResponseDTO softDelete(Long id) ;

    DoctorResponseDTO hardDelete(Long id) ;

}
