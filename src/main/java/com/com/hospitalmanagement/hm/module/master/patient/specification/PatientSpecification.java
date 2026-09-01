package com.com.hospitalmanagement.hm.module.master.patient.specification;



import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.module.master.patient.dto.request.PatientFilterDTO;
import com.com.hospitalmanagement.hm.module.master.patient.entity.PatientEntity;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class PatientSpecification {

    public PatientSpecification(){

    }

    public static Specification<PatientEntity> filter(PatientFilterDTO filter){
        return (root , query , cb) -> {

            List<Predicate> predicates = new ArrayList<>() ;

            if(filter.getStatus() == null){
                predicates.add(
                        cb.notEqual(root.get("status") , StatusEnms.X)
                ) ;
            }
            else{
                predicates.add(
                        cb.equal(root.get("status") , filter.getStatus())
                ) ;
            }

            if(filter.getId() != null ){
                predicates.add(
                        cb.equal(root.get("pId") , filter.getId())
                ) ;
            }


            if(filter.getGlobalSearch() != null && filter.getGlobalSearch().trim().isEmpty()){

                String keyword = "%" + filter.getGlobalSearch().trim().toLowerCase() + "%" ;

                Predicate result = cb.or(
                        cb.like(root.get("pName"), keyword ) ,
                        cb.like(root.get("pGender") , keyword) ,
                        cb.like(root.get("pPhone") , keyword) ,
                        cb.like(root.get("pAddress") , keyword)
                ) ;

            }

            return cb.and(predicates.toArray(new Predicate[0]));
        } ;
    }
}
