package com.smartretailpos.payload.response;

import com.smartretailpos.payload.dto.UserDto;
import lombok.Data;

@Data
public class AuthResponse {

    private String jwt;
    private String message;
    private String title;
    private UserDto user;




}
