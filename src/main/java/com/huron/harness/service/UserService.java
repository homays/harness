package com.huron.harness.service;

import com.huron.harness.domain.dto.PageResult;
import com.huron.harness.domain.dto.UserCreateRequest;
import com.huron.harness.domain.dto.UserResponse;
import com.huron.harness.domain.dto.UserUpdateRequest;

public interface UserService {

    UserResponse createUser(UserCreateRequest request);

    UserResponse updateUser(Long id, UserUpdateRequest request);

    UserResponse getUserById(Long id);

    UserResponse disableUser(Long id);

    UserResponse enableUser(Long id);

    PageResult<UserResponse> pageUsers(long current, long size);
}