package com.com.hospitalmanagement.hm.module.master.doctor.entity;


import com.com.hospitalmanagement.hm.common.enms.DepartmentTypeEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorSpecializationType;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorTypeEnums;
import jakarta.persistence.*;
import lombok.Cleanup;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "m_doctor")
@Getter
@Setter
public class DoctorEntity {

    @Id
    @Column( name = "m_did")
    @GeneratedValue( strategy = GenerationType.SEQUENCE , generator = "m_d_id" )
    @SequenceGenerator( name = "m_d_id" , sequenceName = "m_d_id" , allocationSize = 1 )
    private Long dId ;

    @Column( name = "m_dname" , nullable = false )
    private String dName ;

    @Enumerated(EnumType.STRING)
    @Column( name = "m_dspecialization" , nullable = false )
    private DoctorSpecializationType dSpecialization ;

    @Enumerated(EnumType.STRING)
    @Column( name = "m_dtype" , nullable = false)
    private DoctorTypeEnums dType ;

    @Enumerated(EnumType.STRING)
    @Column( name = "m_ddepartment" , nullable = false )
    private DepartmentTypeEnums dDepartment ;

    @Enumerated(EnumType.STRING)
    @Column( name = "m_dstatus" , nullable = false)
    private StatusEnms status ;

}
