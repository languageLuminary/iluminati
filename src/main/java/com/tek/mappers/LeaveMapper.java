package com.tek.mappers;

import com.tek.dto.response.LeaveResponseDto;
import com.tek.entity.LeaveRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {DoctorMapper.class})
public interface LeaveMapper {

    @Mapping(source = "doctor", target = "doctor") // We are using the DoctorMapper to map the Doctor entity to a SimpleDoctorDto.
    @Mapping(source = "status", target = "status")
    LeaveResponseDto leaveRequestToLeaveResponseDto(LeaveRequest leaveRequest);

    List<LeaveResponseDto> leaveRequestsToLeaveResponseDtos(List<LeaveRequest> leaveRequests);
}