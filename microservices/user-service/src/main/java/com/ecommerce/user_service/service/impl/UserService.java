package com.ecommerce.user_service.service.impl;

import com.ecommerce.user_service.dto.LoginRequestDto;
import com.ecommerce.user_service.dto.UserCreateRequestDto;
import com.ecommerce.user_service.dto.UserResponseDto;

public interface UserService {
    UserResponseDto register(UserCreateRequestDto dto);

    LoginRequestDto login(LoginRequestDto dto);

    UserResponseDto getById(Long id);
}
