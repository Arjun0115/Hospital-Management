package com.com.hospitalmanagement.hm.module.master.patient.entity;


import com.com.hospitalmanagement.hm.common.enms.GenderEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "m_patient")
@Getter
@Setter
public class PatientEntity {

    @Id
    @Column( name = "m_pid")
    @GeneratedValue( strategy = GenerationType.SEQUENCE , generator = "m_p_id" )
    @SequenceGenerator( name = "m_p_id" , sequenceName = "m_p_id" , allocationSize = 1 )
    private Long pId ;

    @Column( name = "m_pname" , nullable = false , length = 50)
    private String pName ;

    @Column( name = "m_page" , nullable = false )
    private long pAge ;

    @Column( name = "m_pgender" , nullable = false)
    private GenderEnums pGender ;

    @Column( name = "m_pphone" , nullable = false)
    private String pPhone ;

    @Column( name = "m_paddress" , nullable = false , length = 150 )
    private String pAddress ;

    @Column( name = "m_pvisitdate")
    private LocalDateTime pVisitDate ;

    @Column( name = "m_padate" )
    private LocalDateTime pAdmitDate ;

    @Column( name = "m_pdisdate" )
    private LocalDateTime pDischargeDate ;

    @Enumerated(EnumType.STRING)
    @Column( name = "m_pstatus" , nullable = false)
    private StatusEnms status ;

}
