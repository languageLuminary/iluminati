package com.tek.repository;

import com.tek.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    @Override
    List<LeaveRequest> findAllById(Iterable<Long> longs);
}
