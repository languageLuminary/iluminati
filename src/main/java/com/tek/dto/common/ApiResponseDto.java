package com.tek.dto.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseDto {

    private String statusCode;
    private String message;
    private Object data;

    public ApiResponseDto(String statusCode, String message) {
        this.statusCode = statusCode;
        this.message = message;
    }
}

