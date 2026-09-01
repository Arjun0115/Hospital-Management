package com.com.hospitalmanagement.hm.module.master.patient.dto.response;


import com.com.hospitalmanagement.hm.common.enms.GenderEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PatientResponseDTO {

    private Long Id ;

    private String name ;

    private long age ;

    private GenderEnums gender ;

    private String phone ;

    private String address ;

    private LocalDateTime visitDate ;

    private LocalDateTime admitDate ;

    private LocalDateTime dischargeDate ;

    private StatusEnms status ;
}
