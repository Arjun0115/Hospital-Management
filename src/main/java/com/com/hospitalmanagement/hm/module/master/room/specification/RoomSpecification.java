package com.com.hospitalmanagement.hm.module.master.room.specification;


import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.module.master.room.dto.request.RoomFilterDTO;
import com.com.hospitalmanagement.hm.module.master.room.entity.RoomEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;


import java.util.ArrayList;
import java.util.List;


public class RoomSpecification {

    public RoomSpecification(){

    }

    public static Specification<RoomEntity> filter (RoomFilterDTO filter){

        return (root , query , cb)->{

            List<Predicate> predicates = new ArrayList<>() ;

            // id filter
            if(filter.getId() != null){

                predicates.add(
                        cb.equal(root.get("rId") , filter.getId())
                ) ;

            }

            // room type
            if(filter.getRType() != null){

                predicates.add(
                        cb.equal(root.get("rType") , filter.getRType())
                ) ;

            }

            // soft filter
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

            // global search
            if(filter.getGlobalSearch() != null && filter.getGlobalSearch().trim().isEmpty()){

                String keyword = "%" + filter.getGlobalSearch().trim().toLowerCase() + "%" ;

                Predicate result = cb.or(
                        cb.like(root.get("rNo") , keyword) ,
                        cb.like(root.get("rType") , keyword)
                ) ;

                predicates.add(result) ;

            }


            return cb.and(predicates.toArray(new Predicate[0]));
        } ;

    }
}
