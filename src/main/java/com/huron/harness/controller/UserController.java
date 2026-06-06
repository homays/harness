package com.huron.harness.controller;

import com.huron.harness.domain.dto.ApiResult;
import com.huron.harness.domain.dto.PageResult;
import com.huron.harness.domain.dto.UserCreateRequest;
import com.huron.harness.domain.dto.UserResponse;
import com.huron.harness.domain.dto.UserUpdateRequest;
import com.huron.harness.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ApiResult<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request) {
        return ApiResult.success(userService.createUser(request));
    }

    @PutMapping("/{id}")
    public ApiResult<UserResponse> updateUser(
            @PathVariable Long id, @RequestBody UserUpdateRequest request) {
        return ApiResult.success(userService.updateUser(id, request));
    }

    @GetMapping("/{id}")
    public ApiResult<UserResponse> getUserById(@PathVariable Long id) {
        return ApiResult.success(userService.getUserById(id));
    }

    @DeleteMapping("/{id}")
    public ApiResult<UserResponse> disableUser(@PathVariable Long id) {
        return ApiResult.success(userService.disableUser(id));
    }

    @PutMapping("/{id}/enable")
    public ApiResult<UserResponse> enableUser(@PathVariable Long id) {
        return ApiResult.success(userService.enableUser(id));
    }

    @GetMapping
    public ApiResult<PageResult<UserResponse>> pageUsers(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size) {
        return ApiResult.success(userService.pageUsers(current, size));
    }
}