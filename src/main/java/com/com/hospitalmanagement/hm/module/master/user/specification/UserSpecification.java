package com.com.hospitalmanagement.hm.module.master.user.specification;


import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import com.com.hospitalmanagement.hm.module.master.user.dto.request.UserFilterDTO;
import com.com.hospitalmanagement.hm.module.master.user.entity.UserEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class UserSpecification {

    public UserSpecification(){

    }

    public static Specification<UserEntity> filter(UserFilterDTO filter){
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>() ;


            // Global Search
            if (filter.getGlobalSearch() != null && !filter.getGlobalSearch().trim().isEmpty()) {

                String search = "%" + filter.getGlobalSearch().trim().toLowerCase() + "%";

                Predicate searchPredicate = cb.or(
                        cb.like(cb.lower(root.get("username")), search),
                        cb.like(cb.lower(root.get("fullName")), search),
                        cb.like(cb.lower(root.get("email")), search),
                        cb.like(cb.lower(root.get("phone")), search),
                        cb.like(cb.lower(root.get("role")), search)
                );

                predicates.add(searchPredicate);
            }

            // Username

            if (filter.getUsername() != null && !filter.getUsername().trim().isEmpty()) {

                String username = "%" + filter.getUsername().trim().toLowerCase() + "%";

                predicates.add(
                        cb.like(
                                cb.lower(root.get("username")), username
                        )
                );
            }


            // Email
            if (filter.getEmail() != null && !filter.getEmail().trim().isEmpty()) {

                String email = "%" + filter.getEmail().trim().toLowerCase() + "%";

                predicates.add(
                        cb.like(
                                cb.lower(root.get("email")), email
                        )
                );
            }


            // Role
            if (filter.getRole() != null
                    && !filter.getRole().trim().isEmpty()) {

                String role = "%" + filter.getRole().trim().toLowerCase() + "%";

                predicates.add(
                        cb.like(
                                cb.lower(root.get("role")), role
                        )
                );
            }


            // Status
            if (filter.getStatus() == null) {

                predicates.add(
                        cb.notEqual( root.get("status"), StatusEnms.X )
                );

            }
            else {
                predicates.add(
                        cb.equal( root.get("status"), filter.getStatus() )
                );
            }


            // Exclude Deleted Records


            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }


}
