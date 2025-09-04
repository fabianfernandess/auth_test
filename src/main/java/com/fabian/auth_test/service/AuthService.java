package com.fabian.auth_test.service;

import com.fabian.auth_test.dto.LoginRequestDto;
import com.fabian.auth_test.dto.UserDto;
import com.fabian.auth_test.entity.User;
import com.fabian.auth_test.exception.UserAlreadyExistsException;
import com.fabian.auth_test.messaging.KafkaProducerService;
import com.fabian.auth_test.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final KafkaProducerService kafkaProducerService;

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    @Transactional
    public void registerUser(UserDto userDto) {
        if (userRepository.findByUsername(userDto.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setEmail(userDto.getEmail());

        userRepository.save(user);
        log.info("User saved to the database: {}", user.getUsername());

        // asynchronously send the email notification via Kafka
        kafkaProducerService.sendEmailNotification(user.getEmail());
    }

    public void loginUser(LoginRequestDto loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );
        log.info("User authenticated: {}", loginRequest.getUsername());
    }
}
