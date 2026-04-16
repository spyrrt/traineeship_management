package services;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import myy803.traineeshipmanagement.domainmodel.User;
import myy803.traineeshipmanagement.dto.UserDto;
import myy803.traineeshipmanagement.mappers.UserMapper;
import myy803.traineeshipmanagement.services.impl.UserServiceImpl;
import myy803.traineeshipmanagement.utils.Role;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserMapper userMapper;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @InjectMocks
    private UserServiceImpl userService;

    private UserDto testUserDto;
    private User testUser;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(passwordEncoder, userMapper);
        
        testUserDto = new UserDto("testuser", "password", Role.STUDENT);

        testUser = new User();
        testUser.setUsername("testuser");
        testUser.setPassword(passwordEncoder.encode("password"));
        testUser.setRole(Role.STUDENT);
    }

    @Test
    void saveUser_shouldEncodePasswordAndSave() {
        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        
        userService.saveUser(testUserDto);
        
        verify(userMapper).save(userCaptor.capture());
        User savedUser = userCaptor.getValue();
        
        assertTrue(passwordEncoder.matches("password", savedUser.getPassword()));
        assertEquals("testuser", savedUser.getUsername());
        assertEquals(Role.STUDENT, savedUser.getRole());
    }

    @Test
    void doesUserExist_shouldReturnTrueWhenUserExists() {
        when(userMapper.findByUsername("existingUser")).thenReturn(Optional.of(testUser));
        
        assertTrue(userService.doesUserExist("existingUser"));
    }

    @Test
    void doesUserExist_shouldReturnFalseWhenUserMissing() {
        when(userMapper.findByUsername("missingUser")).thenReturn(Optional.empty());
        
        assertFalse(userService.doesUserExist("missingUser"));
    }

    @Test
    void findByUsername_shouldReturnUserWhenExists() {
        when(userMapper.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        
        User found = userService.findByUsername("testuser");
        
        assertEquals(testUser, found);
    }

    @Test
    void findByUsername_shouldThrowWhenUserNotFound() {
        when(userMapper.findByUsername("unknown")).thenReturn(Optional.empty());
        
        assertThrows(UsernameNotFoundException.class, () -> {
            userService.findByUsername("unknown");
        });
    }

    @Test
    void doesCommitteeUserExist_shouldReturnTrueWhenOneExists() {
        when(userMapper.findByRole(Role.COMMITTEE))
            .thenReturn(Collections.singletonList(new User()));
            
        assertTrue(userService.doesCommitteeUserExist());
    }

    @Test
    void doesCommitteeUserExist_shouldThrowWhenMultipleExist() {
        when(userMapper.findByRole(Role.COMMITTEE))
            .thenReturn(List.of(new User(), new User()));
            
        assertThrows(IllegalStateException.class, () -> {
            userService.doesCommitteeUserExist();
        });
    }

    @Test
    void doesCommitteeUserExist_shouldReturnFalseWhenNoneExist() {
        when(userMapper.findByRole(Role.COMMITTEE))
            .thenReturn(Collections.emptyList());
            
        assertFalse(userService.doesCommitteeUserExist());
    }
}