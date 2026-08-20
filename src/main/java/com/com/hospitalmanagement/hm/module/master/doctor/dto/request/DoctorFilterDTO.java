package com.com.hospitalmanagement.hm.module.master.doctor.dto.request;


import com.com.hospitalmanagement.hm.common.enms.DepartmentTypeEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorSpecializationType;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorTypeEnums;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DoctorFilterDTO {

    private Long Id ;

    private int page = 0 ;
    private int limit = 10 ;

    private DoctorSpecializationType dSpecialization ;

    private DoctorTypeEnums dType ;

    private DepartmentTypeEnums dDepartment ;

    private StatusEnms status ;

    private String globalSearch ;

}
