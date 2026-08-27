package com.com.hospitalmanagement.hm.module.master.patient.dto.response;


import com.com.hospitalmanagement.hm.common.enms.GenderEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PatientResponseDTO {

    private Long Id ;

    private String name ;

    private long age ;

    private GenderEnums gender ;

    private long phone ;

    private String address ;

    private LocalDateTime admitDate ;

    private LocalDateTime dischargeDate ;

    private StatusEnms status ;
}
