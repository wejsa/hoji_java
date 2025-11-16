package com.hoji2.service.impl;

import com.hoji2.common.dto.ResultCode;
import com.hoji2.common.exception.BusinessException;
import com.hoji2.entity.User;
import com.hoji2.repository.UserRepository;
import com.hoji2.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 사용자 서비스 구현체
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public User createUser(String username, String email, String name) {
        log.info("Creating user: username={}, email={}", username, email);

        // 중복 검증
        if (userRepository.existsByUsername(username)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXISTS, "Username already exists: " + username);
        }
        if (userRepository.existsByEmail(email)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXISTS, "Email already exists: " + email);
        }

        // 사용자 생성
        User user = User.builder()
                .username(username)
                .email(email)
                .name(name)
                .build();

        return userRepository.save(user);
    }

    @Override
    public User getUser(Long id) {
        log.info("Getting user: id={}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_FOUND, "User not found: " + id));
    }

    @Override
    public List<User> getAllUsers() {
        log.info("Getting all users");
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public User updateUser(Long id, String email, String name) {
        log.info("Updating user: id={}, email={}, name={}", id, email, name);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_FOUND, "User not found: " + id));

        // 이메일 중복 검증 (자신의 이메일이 아닌 경우)
        if (email != null && !email.equals(user.getEmail()) && userRepository.existsByEmail(email)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXISTS, "Email already exists: " + email);
        }

        user.update(email, name);
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        log.info("Deleting user: id={}", id);

        if (!userRepository.findById(id).isPresent()) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND, "User not found: " + id);
        }

        userRepository.deleteById(id);
    }
}
