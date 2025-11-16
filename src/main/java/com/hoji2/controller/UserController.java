package com.hoji2.controller;

import com.hoji2.common.dto.ApiResponse;
import com.hoji2.dto.request.UserCreateRequest;
import com.hoji2.dto.request.UserUpdateRequest;
import com.hoji2.dto.response.UserResponse;
import com.hoji2.entity.User;
import com.hoji2.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 사용자 REST API 컨트롤러
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "User", description = "사용자 API")
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "사용자 생성", description = "새로운 사용자를 생성합니다.")
    public ApiResponse<UserResponse> createUser(
            @Valid @RequestBody UserCreateRequest request) {
        log.info("Create user request: {}", request.getUsername());

        User user = userService.createUser(
                request.getUsername(),
                request.getEmail(),
                request.getName()
        );

        return ApiResponse.success(UserResponse.from(user));
    }

    @GetMapping
    @Operation(summary = "사용자 목록 조회", description = "모든 사용자 목록을 조회합니다.")
    public ApiResponse<List<UserResponse>> getAllUsers() {
        log.info("Get all users request");

        List<User> users = userService.getAllUsers();
        List<UserResponse> responses = users.stream()
                .map(UserResponse::from)
                .collect(Collectors.toList());

        return ApiResponse.success(responses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "사용자 조회", description = "ID로 사용자를 조회합니다.")
    public ApiResponse<UserResponse> getUser(
            @Parameter(description = "사용자 ID", required = true)
            @PathVariable Long id) {
        log.info("Get user request: id={}", id);

        User user = userService.getUser(id);
        return ApiResponse.success(UserResponse.from(user));
    }

    @PutMapping("/{id}")
    @Operation(summary = "사용자 수정", description = "사용자 정보를 수정합니다.")
    public ApiResponse<UserResponse> updateUser(
            @Parameter(description = "사용자 ID", required = true)
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request) {
        log.info("Update user request: id={}", id);

        User user = userService.updateUser(
                id,
                request.getEmail(),
                request.getName()
        );

        return ApiResponse.success(UserResponse.from(user));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "사용자 삭제", description = "사용자를 삭제합니다.")
    public ApiResponse<Void> deleteUser(
            @Parameter(description = "사용자 ID", required = true)
            @PathVariable Long id) {
        log.info("Delete user request: id={}", id);

        userService.deleteUser(id);
        return ApiResponse.success();
    }
}
