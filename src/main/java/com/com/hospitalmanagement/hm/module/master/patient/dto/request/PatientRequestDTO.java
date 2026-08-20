package com.com.hospitalmanagement.hm.module.master.patient.dto.request;


import com.com.hospitalmanagement.hm.common.enms.GenderEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PatientRequestDTO {

    private String pName ;

    private long pAge ;

    private GenderEnums pGender ;

    private long pPhone ;

    private String pAddress ;

    private LocalDateTime pAdmitDate ;

    private LocalDateTime pDischargeDate ;

    private StatusEnms status ;
}
