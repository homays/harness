package com.huron.harness.domain.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户表
 */
@Data
@TableName(value = "t_user")
public class User {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户昵称 */
    private String nickname;

    /** 密码(加密存储) */
    private String password;

    /** 手机号 */
    private String mobile;

    /** 头像URL */
    private String avatar;

    /** 状态(0:禁用 1:启用) */
    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}