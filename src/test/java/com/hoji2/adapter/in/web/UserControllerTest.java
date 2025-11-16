package com.hoji2.adapter.in.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hoji2.adapter.in.web.dto.UserDto;
import com.hoji2.domain.model.User;
import com.hoji2.domain.port.in.CreateUserUseCase;
import com.hoji2.domain.port.in.DeleteUserUseCase;
import com.hoji2.domain.port.in.GetUserUseCase;
import com.hoji2.domain.port.in.UpdateUserUseCase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@DisplayName("UserController 테스트")
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CreateUserUseCase createUserUseCase;

    @MockBean
    private GetUserUseCase getUserUseCase;

    @MockBean
    private UpdateUserUseCase updateUserUseCase;

    @MockBean
    private DeleteUserUseCase deleteUserUseCase;

    @Test
    @DisplayName("사용자 생성 API 테스트")
    void createUser() throws Exception {
        // given
        UserDto.CreateRequest request = UserDto.CreateRequest.builder()
                .username("testuser")
                .email("test@example.com")
                .name("Test User")
                .build();

        User user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .name("Test User")
                .build();

        given(createUserUseCase.createUser(any(), any(), any())).willReturn(user);

        // when & then
        mockMvc.perform(post("/api/v1/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.username").value("testuser"));
    }

    @Test
    @DisplayName("사용자 조회 API 테스트")
    void getUser() throws Exception {
        // given
        User user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .name("Test User")
                .build();

        given(getUserUseCase.getUser(anyLong())).willReturn(user);

        // when & then
        mockMvc.perform(get("/api/v1/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.username").value("testuser"));
    }

    @Test
    @DisplayName("전체 사용자 조회 API 테스트")
    void getAllUsers() throws Exception {
        // given
        User user1 = User.builder()
                .username("testuser1")
                .email("test1@example.com")
                .name("Test User 1")
                .build();

        User user2 = User.builder()
                .username("testuser2")
                .email("test2@example.com")
                .name("Test User 2")
                .build();

        given(getUserUseCase.getAllUsers()).willReturn(Arrays.asList(user1, user2));

        // when & then
        mockMvc.perform(get("/api/v1/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    @DisplayName("사용자 수정 API 테스트")
    void updateUser() throws Exception {
        // given
        UserDto.UpdateRequest request = UserDto.UpdateRequest.builder()
                .email("newemail@example.com")
                .name("New Name")
                .build();

        User user = User.builder()
                .username("testuser")
                .email("newemail@example.com")
                .name("New Name")
                .build();

        given(updateUserUseCase.updateUser(anyLong(), any(), any())).willReturn(user);

        // when & then
        mockMvc.perform(put("/api/v1/users/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.email").value("newemail@example.com"));
    }

    @Test
    @DisplayName("사용자 삭제 API 테스트")
    void deleteUser() throws Exception {
        // given
        doNothing().when(deleteUserUseCase).deleteUser(anyLong());

        // when & then
        mockMvc.perform(delete("/api/v1/users/1"))
                .andExpect(status().isNoContent())
                .andExpect(jsonPath("$.success").value(true));
    }
}
