package com.hoji2.domain.port.in;

import com.hoji2.domain.model.User;

/**
 * 사용자 수정 Use Case
 */
public interface UpdateUserUseCase {
    User updateUser(Long id, String email, String name);
}
