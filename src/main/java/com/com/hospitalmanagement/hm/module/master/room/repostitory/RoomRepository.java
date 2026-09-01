package com.com.hospitalmanagement.hm.module.master.room.repostitory;


import com.com.hospitalmanagement.hm.module.master.room.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity , Long> , JpaSpecificationExecutor<RoomEntity> {


}
