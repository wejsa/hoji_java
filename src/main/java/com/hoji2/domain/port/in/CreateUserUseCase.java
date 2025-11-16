package com.hoji2.domain.port.in;

import com.hoji2.domain.model.User;

/**
 * 사용자 생성 Use Case
 */
public interface CreateUserUseCase {
    User createUser(String username, String email, String name);
}
