package myy803.traineeshipmanagement.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.User;
import myy803.traineeshipmanagement.dto.UserDto;
import myy803.traineeshipmanagement.mappers.UserMapper;
import myy803.traineeshipmanagement.services.UserService;
import myy803.traineeshipmanagement.utils.Role;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private UserMapper userMapper;

    public UserServiceImpl() {}

    public UserServiceImpl(BCryptPasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.bCryptPasswordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    @Override
    public void saveUser(UserDto userDto) {
        User user = userDto.toUser(bCryptPasswordEncoder);
        userMapper.save(user);
    }

    @Override
    public boolean doesUserExist(String username) {
        Optional<User> storedUser = userMapper.findByUsername(username);
        return storedUser.isPresent();
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return findByUsername(username);
    }

    @Override
    public boolean doesCommitteeUserExist() {
        List<User> committeeUsers = userMapper.findByRole(Role.COMMITTEE);
        if (committeeUsers.size() > 1) {
            throw new IllegalStateException("Multiple users with the committee role exist.");
        }
        return !committeeUsers.isEmpty();
    }
}
