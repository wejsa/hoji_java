package com.hoji2.service;

import com.hoji2.entity.User;

import java.util.List;

/**
 * 사용자 서비스 인터페이스
 */
public interface UserService {

    /**
     * 사용자 생성
     */
    User createUser(String username, String email, String name);

    /**
     * 사용자 조회
     */
    User getUser(Long id);

    /**
     * 전체 사용자 조회
     */
    List<User> getAllUsers();

    /**
     * 사용자 수정
     */
    User updateUser(Long id, String email, String name);

    /**
     * 사용자 삭제
     */
    void deleteUser(Long id);
}
