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

        DoctorEntity entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found")) ;

        if(entity.getStatus() != StatusEnms.X){

            if(request.getDName() != null){
                entity.setDName(request.getDName());
            }

            if(request.getDSpecialization() != null){
                entity.setDSpecialization(request.getDSpecialization());
            }

            if(request.getDType() != null ){
                entity.setDType(request.getDType());
            }

            if(request.getDDepartment() != null ){
                entity.setDDepartment(request.getDDepartment());
            }

            if(request.getStatus() != StatusEnms.X){
                entity.setStatus(request.getStatus());
            }


            entity = repository.save(entity) ;

        }
        else {
            throw new ResourceNotFoundException("Doctor not found") ;
        }

        return mapper.toResponse(entity) ;
    }

    @Override
    public List<DoctorResponseDTO> getAll(DoctorFilterDTO filter){

        List<DoctorEntity> entities = repository.findAll(DoctorSpecification.filter(filter)) ;

        System.out.println(entities.getFirst().getDId());

        return mapper.toListResponse(entities) ;
    }

    @Override
    public  List<DoctorResponseDTO> getById(Long id){

        repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found")) ;

        DoctorFilterDTO filter = new DoctorFilterDTO() ;
        filter.setId(id);

        List<DoctorEntity> response = repository.findAll(DoctorSpecification.filter(filter)) ;


       return mapper.toListResponse(response) ;
    }

    @Override
    public DoctorResponseDTO softDelete(Long id){

        DoctorEntity entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found")) ;

        entity.setStatus(StatusEnms.X);

        entity = repository.save(entity) ;

        return mapper.toResponse(entity);
    }

    @Override
    public DoctorResponseDTO hardDelete(Long id){

        DoctorEntity entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found")) ;

        DoctorResponseDTO response = mapper.toResponse(entity);

        repository.delete(entity);

        return response;
    }





}
