package com.com.hospitalmanagement.hm.module.master.patient.dto.request;

import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PatientFilterDTO {

    private Long id ;

    private StatusEnms status;

    private String globalSearch ;

}
