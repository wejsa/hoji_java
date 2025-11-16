package com.hoji2.domain.port.out;

import com.hoji2.domain.model.User;

import java.util.List;
import java.util.Optional;

/**
 * 사용자 영속성 포트
 * Adapter에서 구현됩니다.
 */
public interface UserPort {
    User save(User user);
    Optional<User> findById(Long id);
    List<User> findAll();
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    void deleteById(Long id);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
