package com.hoji2.application.service;

import com.hoji2.common.dto.ResultCode;
import com.hoji2.common.exception.BusinessException;
import com.hoji2.domain.model.User;
import com.hoji2.domain.port.in.CreateUserUseCase;
import com.hoji2.domain.port.in.DeleteUserUseCase;
import com.hoji2.domain.port.in.GetUserUseCase;
import com.hoji2.domain.port.in.UpdateUserUseCase;
import com.hoji2.domain.port.out.UserPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 사용자 서비스
 * Use Case 인터페이스 구현
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService implements CreateUserUseCase, GetUserUseCase, UpdateUserUseCase, DeleteUserUseCase {

    private final UserPort userPort;

    @Override
    @Transactional
    public User createUser(String username, String email, String name) {
        log.info("Creating user: username={}, email={}", username, email);

        // 중복 검증
        if (userPort.existsByUsername(username)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXISTS, "Username already exists: " + username);
        }
        if (userPort.existsByEmail(email)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXISTS, "Email already exists: " + email);
        }

        // 사용자 생성
        User user = User.builder()
                .username(username)
                .email(email)
                .name(name)
                .build();

        return userPort.save(user);
    }

    @Override
    public User getUser(Long id) {
        log.info("Getting user: id={}", id);
        return userPort.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_FOUND, "User not found: " + id));
    }

    @Override
    public List<User> getAllUsers() {
        log.info("Getting all users");
        return userPort.findAll();
    }

    @Override
    @Transactional
    public User updateUser(Long id, String email, String name) {
        log.info("Updating user: id={}, email={}, name={}", id, email, name);

        User user = userPort.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_FOUND, "User not found: " + id));

        // 이메일 중복 검증 (자신의 이메일이 아닌 경우)
        if (email != null && !email.equals(user.getEmail()) && userPort.existsByEmail(email)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXISTS, "Email already exists: " + email);
        }

        user.update(email, name);
        return userPort.save(user);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        log.info("Deleting user: id={}", id);

        if (!userPort.findById(id).isPresent()) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND, "User not found: " + id);
        }

        userPort.deleteById(id);
    }
}
