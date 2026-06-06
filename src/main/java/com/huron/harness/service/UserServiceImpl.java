package com.huron.harness.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huron.harness.domain.dto.PageResult;
import com.huron.harness.domain.dto.UserCreateRequest;
import com.huron.harness.domain.dto.UserResponse;
import com.huron.harness.domain.dto.UserUpdateRequest;
import com.huron.harness.domain.exception.ResourceNotFoundException;
import com.huron.harness.domain.model.User;
import com.huron.harness.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(UserCreateRequest request) {
        User user = new User();
        user.setNickname(request.getNickname());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setMobile(request.getMobile());
        user.setAvatar(request.getAvatar());
        user.setStatus(1);
        userMapper.insert(user);
        log.info("用户创建成功, id={}", user.getId());
        return toResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UserUpdateRequest request) {
        User user = getByIdOrThrow(id);
        if (request.getNickname() != null) {
            user.setNickname(request.getNickname());
        }
        if (request.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        if (request.getMobile() != null) {
            user.setMobile(request.getMobile());
        }
        if (request.getAvatar() != null) {
            user.setAvatar(request.getAvatar());
        }
        userMapper.updateById(user);
        log.info("用户更新成功, id={}", id);
        return toResponse(user);
    }

    @Override
    public UserResponse getUserById(Long id) {
        return toResponse(getByIdOrThrow(id));
    }

    @Override
    public UserResponse disableUser(Long id) {
        User user = getByIdOrThrow(id);
        user.setStatus(0);
        userMapper.updateById(user);
        log.info("用户已禁用, id={}", id);
        return toResponse(user);
    }

    @Override
    public UserResponse enableUser(Long id) {
        User user = getByIdOrThrow(id);
        user.setStatus(1);
        userMapper.updateById(user);
        log.info("用户已启用, id={}", id);
        return toResponse(user);
    }

    @Override
    public PageResult<UserResponse> pageUsers(long current, long size) {
        Page<User> page = userMapper.selectPage(
                new Page<>(current, size),
                new LambdaQueryWrapper<User>().orderByDesc(User::getCreateTime)
        );
        List<UserResponse> records = page.getRecords().stream().map(this::toResponse).toList();
        return new PageResult<>(records, page.getTotal(), page.getCurrent(), page.getSize());
    }

    private User getByIdOrThrow(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new ResourceNotFoundException("用户不存在, id=" + id);
        }
        return user;
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(), user.getNickname(), user.getMobile(),
                user.getAvatar(), user.getStatus(),
                user.getCreateTime(), user.getUpdateTime()
        );
    }
}