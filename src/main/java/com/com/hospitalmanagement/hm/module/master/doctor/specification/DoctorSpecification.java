package com.com.hospitalmanagement.hm.module.master.doctor.specification;


import com.com.hospitalmanagement.hm.common.enms.DepartmentTypeEnums;
import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorSpecializationType;
import com.com.hospitalmanagement.hm.common.enms.doctorenms.DoctorTypeEnums;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorFilterDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.entity.DoctorEntity;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class DoctorSpecification {

    public DoctorSpecification(){

    }

    public static Specification<DoctorEntity> filter (DoctorFilterDTO filter){

        return (root , query , cb)-> {

            List<Predicate> predicates = new ArrayList<>() ;

            // id filter
            if(filter.getId() != null){
                predicates.add(
                        cb.notEqual(root.get("status") , StatusEnms.X)
                ) ;
            }

            // status filter soft delete also specific delete
            if(filter.getStatus() == null){
                predicates.add(
                        cb.notEqual(root.get("status"), StatusEnms.X)
                ) ;
            }
            else {
                predicates.add(
                        cb.equal(root.get("status") , filter.getStatus())
                ) ;
            }

            // Doctor specialization filter
            if(filter.getDSpecialization() != null){
                predicates.add(
                        cb.equal(root.get("dSpecialization") , filter.getDSpecialization())
                ) ;
            }

            // Doctor department filter
            if(filter.getDDepartment() != null){
                predicates.add(
                        cb.equal(root.get("dDepartment") , filter.getDDepartment())
                ) ;
            }

            // Doctor type filter
            if(filter.getDType() != null){
                predicates.add(
                       cb.equal(root.get("dType") , filter.getDType())
                ) ;
            }

            if(filter.getGlobalSearch() != null && !filter.getGlobalSearch().trim().isEmpty()){

                String keyword = "%" + filter.getGlobalSearch().trim().toLowerCase() + "%" ;

                Predicate gloablaSearch = cb.or(
                                cb.like(root.get("dSpecialization") , keyword) ,
                                cb.like(root.get("dType") , keyword) ,
                                cb.like(root.get("dDepartment") , keyword)
                ) ;





                predicates.add(gloablaSearch) ;


            }


            return cb.and(predicates.toArray(new Predicate[0]));
        } ;
    }

}
