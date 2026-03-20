package com.tek.dto.response;
import com.tek.entity.enums.LeaveStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveResponseDto {
    private Long leaveId;
    private String startDate;
    private String endDate;
    private String reason;
    private LeaveStatus status;
    private SimpleDoctorDto doctor; // We include the SimpleDoctorDto to provide information about the doctor who requested the leave.
}