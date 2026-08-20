package com.com.hospitalmanagement.hm.module.master.doctor.controller;


import com.com.hospitalmanagement.hm.common.constant.ApiConstant;
import com.com.hospitalmanagement.hm.common.response.ApiResponse;
import com.com.hospitalmanagement.hm.common.response.ResponseBuilder;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorFilterDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorRequestDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.response.DoctorResponseDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.service.DoctorService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiConstant.DOCTOR)
@AllArgsConstructor
public class DoctorController {

    private final DoctorService service ;

    // create the doctor
    @PostMapping
    private ResponseEntity<ApiResponse<DoctorResponseDTO>> create (@RequestBody DoctorRequestDTO request){

        DoctorResponseDTO response = service.create(request) ;

        return ResponseBuilder.create("Doctor" , response) ;
    }

    // update the doctor
    @PutMapping("/{id}")
    private ResponseEntity<ApiResponse<DoctorResponseDTO>> update(@PathVariable Long id
            , @RequestBody DoctorRequestDTO request ){

        DoctorResponseDTO response = service.update(id , request) ;

        return ResponseBuilder.update("Doctor" , response) ;
    }

    @GetMapping
    private ResponseEntity<ApiResponse<List<DoctorResponseDTO>>> getAll(DoctorFilterDTO filter){

        List<DoctorResponseDTO> listResponse = service.getAll(filter) ;

        return ResponseBuilder.fetch("Doctor" , listResponse) ;

    }



}
