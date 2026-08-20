package com.com.hospitalmanagement.hm.module.master.doctor.repository;

import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.module.master.doctor.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntity , Long>
                                 , JpaSpecificationExecutor<DoctorEntity> {








}
