package com.hoji2.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 사용자 수정 요청
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "사용자 수정 요청")
public class UserUpdateRequest {
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    @Schema(description = "이메일", example = "john@example.com")
    private String email;

    @Size(max = 100, message = "Name must not exceed 100 characters")
    @Schema(description = "이름", example = "John Doe")
    private String name;
}
