package com.com.hospitalmanagement.hm.module.master.room.entity;


import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.roomenms.RoomTypesEnums;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table( name = "m_room")
@Getter
@Setter
public class RoomEntity {

    @Id
    @Column( name = "m_rid")
    @GeneratedValue( strategy = GenerationType.SEQUENCE , generator = "m_r_id" )
    @SequenceGenerator( name = "m_r_id" , sequenceName = "m_r_id" , allocationSize = 1 )
    private Long rId ;

    @Column( name = "m_rno" , nullable = false)
    private long rNo ;

    @Enumerated(EnumType.STRING)
    @Column( name = "m_rtype" , nullable = false)
    private RoomTypesEnums rType ;

    @Enumerated(EnumType.STRING)
    @Column( name = "m_rstatus" , nullable = false)
    private StatusEnms status ;

}
