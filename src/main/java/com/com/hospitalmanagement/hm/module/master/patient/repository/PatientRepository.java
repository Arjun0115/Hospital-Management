package com.com.hospitalmanagement.hm.module.master.patient.repository;



import com.com.hospitalmanagement.hm.module.master.patient.entity.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity , Long>
                                        , JpaSpecificationExecutor<PatientEntity> {
}
