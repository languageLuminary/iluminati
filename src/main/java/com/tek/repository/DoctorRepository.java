package com.tek.repository;

import com.tek.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    // This method is used to find a doctor by their email address. It is used for login and to check if a doctor with a given email already exists during registration.
    Optional<Doctor> findByDoctorEmail(String doctorEmail);

    @Query("SELECT d FROM Doctor d WHERE " +
            "LOWER(d.doctorName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(d.specialization) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(d.location) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Doctor> searchDoctors(@Param("query") String query);


}