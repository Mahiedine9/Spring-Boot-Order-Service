package com.ordermanagement.withdrawal.application;

import com.ordermanagement.withdrawal.component.UserCatalog;
import com.ordermanagement.withdrawal.domain.exception.UserException;
import com.ordermanagement.withdrawal.domain.model.User;
import com.ordermanagement.withdrawal.domain.model.UserRole;
import com.ordermanagement.withdrawal.domain.port.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User mockUser;
    private UserCatalog mockCatalog;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockUser = User.builder()
                .id(1L)
                .login("john")
                .name("John Doe")
                .customerNo("C123")
                .isActive(true)
                .role(UserRole.CLIENT)
                .build();

        mockCatalog = UserCatalog.with(Set.of(mockUser));
    }

    @Test
    void shouldReturnListOfUsers() {
        when(userRepository.get()).thenReturn(mockCatalog);

        Set<User> result = userService.listUsers();

        assertEquals(1, result.size());
        assertTrue(result.contains(mockUser));
    }

    @Test
    void shouldReturnUserById() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));

        User found = userService.getUser(1L);

        assertEquals("john", found.getLogin());
        assertEquals(1L, found.getId());
    }

    @Test
    void shouldThrowWhenUserNotFoundById() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UserException.class, () -> userService.getUser(1L));
    }

    @Test
    void shouldReturnUserByLogin() {
        when(userRepository.findByLogin("john")).thenReturn(Optional.of(mockUser));

        User found = userService.getUserByLogin("john");

        assertEquals("john", found.getLogin());
    }

    @Test
    void shouldThrowWhenUserNotFoundByLogin() {
        when(userRepository.findByLogin("john")).thenReturn(Optional.empty());

        assertThrows(UserException.class, () -> userService.getUserByLogin("john"));
    }

    @Test
    void shouldReturnUserByCustomerNo() {
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.of(mockUser));

        User found = userService.getUserByCustomerNo("C123");

        assertEquals("C123", found.getCustomerNo());
    }

    @Test
    void shouldThrowWhenUserNotFoundByCustomerNo() {
        when(userRepository.findByCustomerNo("C123")).thenReturn(Optional.empty());

        assertThrows(UserException.class, () -> userService.getUserByCustomerNo("C123"));
    }

    @Test
    void shouldCreateUserSuccessfully() {
        User newUser = User.builder()
                .id(2L)
                .login("jane")
                .customerNo("C456")
                .name("Jane Doe")
                .isActive(true)
                .role(UserRole.CLIENT)
                .build();

        when(userRepository.findByLogin("jane")).thenReturn(Optional.empty());
        when(userRepository.get()).thenReturn(mockCatalog);

        userService.createUser(newUser);

        ArgumentCaptor<UserCatalog> captor = ArgumentCaptor.forClass(UserCatalog.class);
        verify(userRepository).save(captor.capture());

        assertEquals(2, captor.getValue().getUsers().size());
        assertTrue(captor.getValue().getUsers().contains(newUser));
    }

    @Test
    void shouldThrowWhenCreatingUserWithExistingLogin() {
        when(userRepository.findByLogin("john")).thenReturn(Optional.of(mockUser));

        assertThrows(UserException.class, () -> userService.createUser(mockUser));
    }

    @Test
    void shouldUpdateUserSuccessfully() {
        User updated = User.builder()
                .id(1L)
                .login("john")
                .name("John Updated")
                .customerNo("C123")
                .isActive(true)
                .role(UserRole.CLIENT)
                .build();

        when(userRepository.get()).thenReturn(mockCatalog);

        userService.updateUser(updated);

        ArgumentCaptor<UserCatalog> captor = ArgumentCaptor.forClass(UserCatalog.class);
        verify(userRepository).save(captor.capture());

        assertTrue(captor.getValue().getUsers().contains(updated));
    }

    @Test
    void shouldThrowWhenUpdatingUserThatDoesNotExist() {
        User unknown = User.builder()
                .id(99L)
                .login("unknown")
                .build();

        when(userRepository.get()).thenReturn(mockCatalog);

        assertThrows(UserException.class, () -> userService.updateUser(unknown));
    }

    @Test
    void shouldDeleteUserSuccessfully() {
        when(userRepository.get()).thenReturn(mockCatalog);

        userService.deleteUser(1L);

        ArgumentCaptor<UserCatalog> captor = ArgumentCaptor.forClass(UserCatalog.class);
        verify(userRepository).save(captor.capture());

        assertEquals(0, captor.getValue().getUsers().size());
    }

    @Test
    void shouldThrowWhenDeletingUnknownUser() {
        when(userRepository.get()).thenReturn(UserCatalog.with(Set.of()));

        assertThrows(UserException.class, () -> userService.deleteUser(1L));
    }
}
