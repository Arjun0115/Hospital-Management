package com.com.hospitalmanagement.hm.module.master.doctor.service.impl;

import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.exception.ResourceNotFoundException;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorFilterDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorRequestDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.response.DoctorResponseDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.entity.DoctorEntity;
import com.com.hospitalmanagement.hm.module.master.doctor.mapper.DoctorMapper;
import com.com.hospitalmanagement.hm.module.master.doctor.repository.DoctorRepository;
import com.com.hospitalmanagement.hm.module.master.doctor.service.DoctorService;
import com.com.hospitalmanagement.hm.module.master.doctor.specification.DoctorSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repository ;
    private final DoctorMapper mapper ;

    @Override
    public DoctorResponseDTO create(DoctorRequestDTO request){

        DoctorEntity entity = new DoctorEntity() ;

        entity.setDName(request.getDName());
        entity.setDType(request.getDType());
        entity.setDSpecialization(request.getDSpecialization());
        entity.setDDepartment(request.getDDepartment());

        if(request.getStatus() == null ){
            entity.setStatus(StatusEnms.A);
        }
        else{
            entity.setStatus(request.getStatus());
        }

        entity = repository.save(entity) ;

        return mapper.toResponse(entity) ;
    }

    @Override
    public DoctorResponseDTO update(Long id , DoctorRequestDTO request){

        DoctorEntity entitie = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found")) ;

        if(entitie.getStatus() != StatusEnms.X){

            if(request.getDName() != null){
                entitie.setDName(request.getDName());
            }

            if(request.getDSpecialization() != null){
                entitie.setDSpecialization(request.getDSpecialization());
            }

            if(request.getDType() != null ){
                entitie.setDType(request.getDType());
            }

            if(request.getDDepartment() != null ){
                entitie.setDDepartment(request.getDDepartment());
            }

            entitie.setStatus(request.getStatus());

            entitie = repository.save(entitie) ;

        }
        else {
            throw new ResourceNotFoundException("Doctor not found") ;
        }

        return mapper.toResponse(entitie) ;
    }

    @Override
    public List<DoctorResponseDTO> getAll(DoctorFilterDTO filter){

        List<DoctorEntity> entities = repository.findAll(DoctorSpecification.filter(filter)) ;

        return mapper.toListResponse(entities) ;
    }






}
