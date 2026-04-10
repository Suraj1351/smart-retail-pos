package com.smartretailpos.service;

import com.smartretailpos.expections.UserException;
import com.smartretailpos.payload.dto.UserDto;
import com.smartretailpos.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse signup(UserDto userDto) throws UserException;
    AuthResponse login(UserDto userDto) throws UserException;

}
