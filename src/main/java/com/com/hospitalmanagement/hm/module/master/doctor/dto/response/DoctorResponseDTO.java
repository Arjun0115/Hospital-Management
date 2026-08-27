package com.com.hospitalmanagement.hm.module.master.doctor.dto.response;


import com.com.hospitalmanagement.hm.common.enms.DepartmentTypeEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorSpecializationType;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorTypeEnums;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DoctorResponseDTO {

    private Long Id ;

    private String name ;

    private DoctorSpecializationType specialization ;

    private DoctorTypeEnums type ;

    private DepartmentTypeEnums department ;

    private StatusEnms status ;

}
