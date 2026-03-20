package com.tek.entity;

import com.tek.entity.enums.LeaveStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequest extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long leaveId;

    private LocalDate startDate; // We are using LocalDate because we only need to store the date, not the time, for the leave request.

    private LocalDate endDate; // We are using LocalDate because we only need to store the date, not the time, for the leave request.

    private String reason;


    @Enumerated(EnumType.STRING)
    private LeaveStatus status;


    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

}