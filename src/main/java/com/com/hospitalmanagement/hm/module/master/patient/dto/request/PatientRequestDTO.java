package com.com.hospitalmanagement.hm.module.master.patient.dto.request;


import com.com.hospitalmanagement.hm.common.enms.GenderEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PatientRequestDTO {

    private String pName ;

    private long pAge ;

    private GenderEnums pGender ;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String pPhone ;

    private String pAddress ;

    private LocalDateTime pVisitDate ;

    private LocalDateTime pAdmitDate ;

    private LocalDateTime pDischargeDate ;

    private StatusEnms status ;
}
