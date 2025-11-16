package com.hoji2.domain.model;

import com.hoji2.domain.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 사용자 도메인 모델
 */
@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(length = 100)
    private String name;

    @Builder
    public User(String username, String email, String name) {
        this.username = username;
        this.email = email;
        this.name = name;
    }

    /**
     * 사용자 정보 수정
     */
    public void update(String email, String name) {
        if (email != null && !email.isEmpty()) {
            this.email = email;
        }
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }
}
