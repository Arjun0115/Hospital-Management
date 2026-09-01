package com.com.hospitalmanagement.hm.module.master.user.repository;

import com.com.hospitalmanagement.hm.module.master.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserRepository extends JpaRepository<UserEntity , Long> , JpaSpecificationExecutor<UserEntity> {
}
