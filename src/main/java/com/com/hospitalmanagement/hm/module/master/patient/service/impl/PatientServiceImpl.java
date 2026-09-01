package com.com.hospitalmanagement.hm.module.master.patient.service.impl;

import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.exception.ResourceNotFoundException;
import com.com.hospitalmanagement.hm.module.master.patient.dto.request.PatientFilterDTO;
import com.com.hospitalmanagement.hm.module.master.patient.dto.request.PatientRequestDTO;
import com.com.hospitalmanagement.hm.module.master.patient.dto.response.PatientResponseDTO;
import com.com.hospitalmanagement.hm.module.master.patient.entity.PatientEntity;
import com.com.hospitalmanagement.hm.module.master.patient.mapper.PatientMapper;
import com.com.hospitalmanagement.hm.module.master.patient.repository.PatientRepository;
import com.com.hospitalmanagement.hm.module.master.patient.service.PatientService;
import com.com.hospitalmanagement.hm.module.master.patient.specification.PatientSpecification;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@AllArgsConstructor
public class PatientServiceImpl implements PatientService {

    private PatientRepository repository ;
    private PatientMapper mapper ;

    @Override
    public PatientResponseDTO create(PatientRequestDTO request) {

        PatientEntity entity = new PatientEntity() ;

        entity.setPName(request.getPName());
        entity.setPAge(request.getPAge());
        entity.setPGender(request.getPGender());
        entity.setPPhone(request.getPPhone());
        entity.setPAddress(request.getPAddress());

        if (request.getPVisitDate() == null) {
            entity.setPVisitDate(LocalDateTime.now());
        } else {
            entity.setPVisitDate(request.getPVisitDate());
        }



        entity.setPAdmitDate(request.getPAdmitDate());
        entity.setPDischargeDate(request.getPDischargeDate()) ;


        if(request.getStatus() == null){
            entity.setStatus(StatusEnms.A);
        }
        else{
            entity.setStatus(request.getStatus());
        }

        entity = repository.save(entity) ;

        return mapper.toResponse(entity);
    }

    @Override
    public PatientResponseDTO update(Long id, PatientRequestDTO request) {

        PatientEntity entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Patient not found")) ;

        if(entity.getStatus() != StatusEnms.X){

            if( request.getPName() != null ){
                entity.setPName(request.getPName());
            }

            if( request.getPAge() != 0 ){
                entity.setPAge(request.getPAge());
            }

            if( request.getPGender() != null ){
                entity.setPGender(request.getPGender());
            }

            if( request.getPPhone() != null ){
                entity.setPPhone(request.getPPhone());
            }

            if( request.getPAddress() != null ){
                entity.setPAddress(request.getPAddress());
            }

            if( request.getPVisitDate() != null ){
                entity.setPVisitDate(request.getPVisitDate());
            }


            if( request.getPAdmitDate() != null ){
                entity.setPAdmitDate(request.getPAdmitDate());
            }


            if( request.getPDischargeDate() != null ){
                entity.setPDischargeDate(request.getPDischargeDate());
            }

            if(request.getStatus() != StatusEnms.X){
                entity.setStatus(request.getStatus());
            }


            entity = repository.save(entity) ;

        }
        else {
            throw new ResourceNotFoundException("Doctor not found") ;
        }


        return mapper.toResponse(entity);
    }

    @Override
    public List<PatientResponseDTO> getAll(PatientFilterDTO filter) {

       List<PatientEntity> responses = repository.findAll(PatientSpecification.filter(filter)) ;

       return mapper.toResponseList(responses) ;
    }

    @Override
    public List<PatientResponseDTO> getById(Long id) {

        repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Patient not found")) ;

        PatientFilterDTO filter = new PatientFilterDTO() ;
        filter.setId(id);

        List<PatientEntity> response = repository.findAll(PatientSpecification.filter(filter)) ;

        return mapper.toResponseList(response) ;
    }

    @Override
    public PatientResponseDTO softDelete(Long id) {

       PatientEntity entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Patient not found")) ;

       entity.setStatus(StatusEnms.X);

       entity = repository.save(entity) ;

       return mapper.toResponse(entity) ;
    }

    @Override
    public PatientResponseDTO hardDelete(Long id) {

        PatientEntity entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Patient not found")) ;

        PatientResponseDTO response = mapper.toResponse(entity) ;

        repository.delete(entity) ;

        return response ;
    }
}
