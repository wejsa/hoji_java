package com.hoji2.adapter.in.web.dto;

import com.hoji2.domain.model.User;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 사용자 DTO
 */
public class UserDto {

    /**
     * 사용자 생성 요청
     */
    @Getter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "사용자 생성 요청")
    public static class CreateRequest {
        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
        @Schema(description = "사용자명", example = "john_doe", required = true)
        private String username;

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @Size(max = 100, message = "Email must not exceed 100 characters")
        @Schema(description = "이메일", example = "john@example.com", required = true)
        private String email;

        @Size(max = 100, message = "Name must not exceed 100 characters")
        @Schema(description = "이름", example = "John Doe")
        private String name;
    }

    /**
     * 사용자 수정 요청
     */
    @Getter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "사용자 수정 요청")
    public static class UpdateRequest {
        @Email(message = "Invalid email format")
        @Size(max = 100, message = "Email must not exceed 100 characters")
        @Schema(description = "이메일", example = "john@example.com")
        private String email;

        @Size(max = 100, message = "Name must not exceed 100 characters")
        @Schema(description = "이름", example = "John Doe")
        private String name;
    }

    /**
     * 사용자 응답
     */
    @Getter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "사용자 응답")
    public static class Response {
        @Schema(description = "사용자 ID", example = "1")
        private Long id;

        @Schema(description = "사용자명", example = "john_doe")
        private String username;

        @Schema(description = "이메일", example = "john@example.com")
        private String email;

        @Schema(description = "이름", example = "John Doe")
        private String name;

        @Schema(description = "생성 시간")
        private LocalDateTime createdAt;

        @Schema(description = "수정 시간")
        private LocalDateTime updatedAt;

        public static Response from(User user) {
            return Response.builder()
                    .id(user.getId())
                    .username(user.getUsername())
                    .email(user.getEmail())
                    .name(user.getName())
                    .createdAt(user.getCreatedAt())
                    .updatedAt(user.getUpdatedAt())
                    .build();
        }
    }
}
