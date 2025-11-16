package com.hoji2.domain.port.in;

import com.hoji2.domain.model.User;

import java.util.List;

/**
 * 사용자 조회 Use Case
 */
public interface GetUserUseCase {
    User getUser(Long id);
    List<User> getAllUsers();
}
