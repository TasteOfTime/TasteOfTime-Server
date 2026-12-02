package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.User;
import com.tasteoftime.server.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public  UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public void Register (String userID, String password, String nickname)
    {
        if (userRepository.existsByUserID(userID))
        {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }

        String encodedPassword = passwordEncoder.encode(password);

        User user = new User(userID, encodedPassword, nickname);

        userRepository.save(user);
    }
}
