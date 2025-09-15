package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.User;
import com.NIRDA.Knowledge.Respository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public List<User> getAll() { return userRepository.findAll(); }

    public User getById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User create(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        user.setPassword_hash(passwordEncoder.encode(user.getPassword_hash()));
        return userRepository.save(user);
    }

    public User update(UUID id, User userDetails) {
        User user = getById(id);

        if (userDetails.getFullName() != null) user.setFullName(userDetails.getFullName());
        if (userDetails.getOrganization() != null) user.setOrganization(userDetails.getOrganization());
        if (userDetails.getPhoneNumber() != null) user.setPhoneNumber(userDetails.getPhoneNumber());
        if (userDetails.getUserType() != null) user.setUserType(userDetails.getUserType());
        if (userDetails.getIsActive() != null) user.setIsActive(userDetails.getIsActive());


        if (userDetails.getPassword_hash() != null) {
            user.setPassword_hash(passwordEncoder.encode(userDetails.getPassword_hash()));
        }

        return userRepository.save(user);
    }

    public void delete(UUID id) { userRepository.deleteById(id); }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));


        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword_hash())
                .authorities("USER")
                .build();
    }
}
