package com.com.hospitalmanagement.hm.module.master.patient.controller;


import com.com.hospitalmanagement.hm.common.constant.ApiConstant;
import com.com.hospitalmanagement.hm.common.response.ApiResponse;
import com.com.hospitalmanagement.hm.common.response.ResponseBuilder;
import com.com.hospitalmanagement.hm.module.master.patient.dto.request.PatientFilterDTO;
import com.com.hospitalmanagement.hm.module.master.patient.dto.request.PatientRequestDTO;
import com.com.hospitalmanagement.hm.module.master.patient.dto.response.PatientResponseDTO;
import com.com.hospitalmanagement.hm.module.master.patient.service.PatientService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiConstant.PATIENT)
@AllArgsConstructor
public class PatientController {

    private final PatientService service ;


    // create
    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponseDTO>> create(@RequestBody PatientRequestDTO request){

        PatientResponseDTO response = service.create(request) ;

        return ResponseBuilder.create("Patient" , response);
    }

    // list data
    @GetMapping
    public ResponseEntity<ApiResponse<List<PatientResponseDTO>>> getAll(PatientFilterDTO filter){

        List<PatientResponseDTO> responses = service.getAll(filter) ;

        return ResponseBuilder.fetch("Patient" , responses);
    }

    // update
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponseDTO>> update(@PathVariable Long id
            , @RequestBody PatientRequestDTO request){

        PatientResponseDTO response = service.update(id , request) ;

        return ResponseBuilder.update("Patient" , response) ;
    }

    // search by id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<List<PatientResponseDTO>>> getById(@PathVariable Long id){

        List<PatientResponseDTO> response = service.getById(id) ;

        return ResponseBuilder.fetch("Patient" , response) ;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponseDTO>> softDelete(@PathVariable Long id){

        PatientResponseDTO response = service.softDelete(id) ;

        return ResponseBuilder.delete("Patient" , response) ;
    }

    @DeleteMapping("/hard/{id}")
    public ResponseEntity<ApiResponse<PatientResponseDTO>> hardDelete(@PathVariable Long id){

        PatientResponseDTO response = service.hardDelete(id) ;

        return ResponseBuilder.delete("Patient" , response) ;
    }


}
