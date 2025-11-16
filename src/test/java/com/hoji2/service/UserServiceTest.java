package com.hoji2.service;

import com.hoji2.common.exception.BusinessException;
import com.hoji2.entity.User;
import com.hoji2.repository.UserRepository;
import com.hoji2.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UserService 테스트")
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .username("testuser")
                .email("test@example.com")
                .name("Test User")
                .build();
    }

    @Test
    @DisplayName("사용자 생성 성공")
    void createUser_Success() {
        // given
        given(userRepository.existsByUsername(anyString())).willReturn(false);
        given(userRepository.existsByEmail(anyString())).willReturn(false);
        given(userRepository.save(any(User.class))).willReturn(testUser);

        // when
        User created = userService.createUser("testuser", "test@example.com", "Test User");

        // then
        assertThat(created).isNotNull();
        assertThat(created.getUsername()).isEqualTo("testuser");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    @DisplayName("사용자 생성 실패 - 중복된 사용자명")
    void createUser_FailDuplicateUsername() {
        // given
        given(userRepository.existsByUsername(anyString())).willReturn(true);

        // when & then
        assertThatThrownBy(() ->
                userService.createUser("testuser", "test@example.com", "Test User"))
                .isInstanceOf(BusinessException.class);
    }

    @Test
    @DisplayName("사용자 조회 성공")
    void getUser_Success() {
        // given
        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));

        // when
        User found = userService.getUser(1L);

        // then
        assertThat(found).isNotNull();
        assertThat(found.getUsername()).isEqualTo("testuser");
    }

    @Test
    @DisplayName("사용자 조회 실패 - 존재하지 않는 사용자")
    void getUser_FailNotFound() {
        // given
        given(userRepository.findById(1L)).willReturn(Optional.empty());

        // when & then
        assertThatThrownBy(() -> userService.getUser(1L))
                .isInstanceOf(BusinessException.class);
    }

    @Test
    @DisplayName("전체 사용자 조회 성공")
    void getAllUsers_Success() {
        // given
        User user2 = User.builder()
                .username("testuser2")
                .email("test2@example.com")
                .name("Test User 2")
                .build();
        given(userRepository.findAll()).willReturn(Arrays.asList(testUser, user2));

        // when
        List<User> users = userService.getAllUsers();

        // then
        assertThat(users).hasSize(2);
    }

    @Test
    @DisplayName("사용자 삭제 성공")
    void deleteUser_Success() {
        // given
        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));
        doNothing().when(userRepository).deleteById(1L);

        // when
        userService.deleteUser(1L);

        // then
        verify(userRepository, times(1)).deleteById(1L);
    }
}
