package com.huron.harness.domain.dto;

import lombok.Data;

@Data
public class UserUpdateRequest {

    private String nickname;
    private String password;
    private String mobile;
    private String avatar;
}