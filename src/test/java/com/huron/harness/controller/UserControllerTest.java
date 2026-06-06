package com.huron.harness.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.huron.harness.domain.dto.UserCreateRequest;
import com.huron.harness.domain.dto.UserUpdateRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@Rollback
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/users - 创建用户成功")
    void createUser() throws Exception {
        UserCreateRequest req = new UserCreateRequest();
        req.setNickname("测试用户");
        req.setPassword("secret123");
        req.setMobile("13800001111");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.nickname").value("测试用户"))
                .andExpect(jsonPath("$.data.mobile").value("13800001111"))
                .andExpect(jsonPath("$.data.status").value(1));
    }

    @Test
    @DisplayName("POST /api/users - 手机号格式错误返回业务400")
    void createUserWithInvalidMobile() throws Exception {
        UserCreateRequest req = new UserCreateRequest();
        req.setNickname("测试用户");
        req.setPassword("secret123");
        req.setMobile("abc");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400));
    }

    @Test
    @DisplayName("GET /api/users/{id} - 查询用户成功")
    void getUserById() throws Exception {
        // 先创建一个用户
        UserCreateRequest req = new UserCreateRequest();
        req.setNickname("查询测试");
        req.setPassword("secret123");
        req.setMobile("13800002222");

        String createResp = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readTree(createResp).path("data").path("id").asLong();

        // 查询该用户
        mockMvc.perform(get("/api/users/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(id))
                .andExpect(jsonPath("$.data.nickname").value("查询测试"));
    }

    @Test
    @DisplayName("GET /api/users/{id} - 用户不存在返回业务404")
    void getUserByIdNotFound() throws Exception {
        mockMvc.perform(get("/api/users/99999"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(404));
    }

    @Test
    @DisplayName("PUT /api/users/{id} - 更新用户昵称成功")
    void updateUser() throws Exception {
        // 先创建一个用户
        UserCreateRequest req = new UserCreateRequest();
        req.setNickname("更新前");
        req.setPassword("secret123");
        req.setMobile("13800003333");

        String createResp = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readTree(createResp).path("data").path("id").asLong();

        // 更新昵称
        UserUpdateRequest updateReq = new UserUpdateRequest();
        updateReq.setNickname("更新后");

        mockMvc.perform(put("/api/users/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateReq)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.nickname").value("更新后"));
    }

    @Test
    @DisplayName("DELETE /api/users/{id} - 禁用用户成功")
    void disableUser() throws Exception {
        // 先创建一个用户
        UserCreateRequest req = new UserCreateRequest();
        req.setNickname("禁用测试");
        req.setPassword("secret123");
        req.setMobile("13800004444");

        String createResp = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readTree(createResp).path("data").path("id").asLong();

        // 禁用
        mockMvc.perform(delete("/api/users/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value(0));
    }

    @Test
    @DisplayName("PUT /api/users/{id}/enable - 启用用户成功")
    void enableUser() throws Exception {
        // 先创建并禁用一个用户
        UserCreateRequest req = new UserCreateRequest();
        req.setNickname("启用测试");
        req.setPassword("secret123");
        req.setMobile("13800005555");

        String createResp = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readTree(createResp).path("data").path("id").asLong();

        // 先禁用
        mockMvc.perform(delete("/api/users/" + id))
                .andExpect(status().isOk());

        // 再启用
        mockMvc.perform(put("/api/users/" + id + "/enable"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value(1));
    }

    @Test
    @DisplayName("GET /api/users - 分页查询成功")
    void pageUsers() throws Exception {
        // 创建一个用户保证有数据
        UserCreateRequest req = new UserCreateRequest();
        req.setNickname("分页测试");
        req.setPassword("secret123");
        req.setMobile("13800006666");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        // 分页查询
        mockMvc.perform(get("/api/users")
                        .param("current", "1")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.total").isNumber());
    }
}