package com.tek.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
    private Long userId;
    private String userName;
    private String userEmail;
    private String role;
    private String token;

}
