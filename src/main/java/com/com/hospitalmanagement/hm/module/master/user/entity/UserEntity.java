package com.com.hospitalmanagement.hm.module.master.user.entity;


import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Table( name = "m_user")
@Getter
@Setter
public class UserEntity {

    @Id
    @Column( name = "m_uid")
    @GeneratedValue( strategy = GenerationType.SEQUENCE , generator = "m_u_id" )
    @SequenceGenerator( name = "m_u_id" , sequenceName = "m_u_id" , allocationSize = 1 )
    private Long Id ;

    @Column(name = "m_username", nullable = false, unique = true)
    private String uUsername;

    @Column(name = "m_ufullname", nullable = false)
    private String uFullName;

    @Column(name = "m_uemail", unique = true)
    private String uEmail;

    @Column(name = "m_uphone", length = 10)
    private String uPhone;

    @Column(name = "m_upassword", nullable = false)
    private String uPassword;

    @Column(name = "m_urole")
    private String uRole;

    @Column(name = "m_ucreatedat")
    private LocalDateTime uCreatedAt;

    @Column(name = "m_uupdatedat")
    private LocalDateTime uUpdatedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "m_ustatus")
    private StatusEnms status;


}
